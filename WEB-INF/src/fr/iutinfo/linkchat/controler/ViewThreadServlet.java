package fr.iutinfo.linkchat.controler;

import fr.iutinfo.linkchat.dao.MessageDAO;
import fr.iutinfo.linkchat.dao.ThreadDAO;
import fr.iutinfo.linkchat.dao.UserDAO;
import fr.iutinfo.linkchat.dto.Message;
import fr.iutinfo.linkchat.dto.MyThread;
import fr.iutinfo.linkchat.dto.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@WebServlet("/viewThread")
public class ViewThreadServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Récupération du thread
        int threadId = Integer.parseInt(request.getParameter("tno"));
        HttpSession session = request.getSession();
        User user = (User)session.getAttribute("user");

        ThreadDAO threadDAO = null;
        try {
            threadDAO = new ThreadDAO();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        MyThread myThread = null;
        try {
            myThread = threadDAO.findById(threadId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        // Récupération des messages associés à ce thread
        MessageDAO messageDAO = null;
        try {
            messageDAO = new MessageDAO();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        List<Message> messages = null;
        try {
            messages = messageDAO.findAllByThread(threadId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        // Récupération des utilisateurs associés à ce thread
        UserDAO userDAO = null;
        try {
            userDAO = new UserDAO();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        List<User> users = null;
        try {
            users = userDAO.findAllByThread(threadId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        HashMap<Message, User> author = new HashMap<>();
        for(Message mes : messages){
            try {
                author.put(mes, userDAO.findUserByMmo(mes.mno()));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        List<MyThread> threads = null;
        try {
            threads = threadDAO.listThreadByUserId(user.uno());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        List<Message> likedMessage = new ArrayList<>();
        for (Message m : messages) {
            try {
                if (messageDAO.userLikeMessage(user.uno(), m.mno())){
                    likedMessage.add(m);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        // Passage des données à la JSP
        request.setAttribute("thread", myThread);
        request.setAttribute("messages", messages);
        request.setAttribute("users", users);
        request.setAttribute("author", author);
        request.setAttribute("threads",threads);
        request.setAttribute("likedMessage",likedMessage);

        // Redirection vers la JSP
        request.getRequestDispatcher("WEB-INF/vue/viewThread.jsp").forward(request, response);
    }
}

