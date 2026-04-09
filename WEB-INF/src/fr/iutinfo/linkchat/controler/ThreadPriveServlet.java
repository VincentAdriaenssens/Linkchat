package fr.iutinfo.linkchat.controler;

import fr.iutinfo.linkchat.dao.ThreadDAO;
import fr.iutinfo.linkchat.dto.MyThread;
import fr.iutinfo.linkchat.dto.User;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/afficherThreadPrive")
public class ThreadPriveServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User)session.getAttribute("user");

        ThreadDAO threadDAO = null;
        try {
            threadDAO = new ThreadDAO();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        List<MyThread> threads = null;
        try {
            threads = threadDAO.listThreadByUserId(user.uno());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        List<MyThread> allThreads = null;
        try {
            allThreads = threadDAO.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        request.setAttribute("threads",threads);
        request.setAttribute("allThreads",allThreads);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/vue/thread_prive.jsp");
        dispatcher.forward(request, response);
    }
}

