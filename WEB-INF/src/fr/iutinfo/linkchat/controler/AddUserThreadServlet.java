package fr.iutinfo.linkchat.controler;

import fr.iutinfo.linkchat.dao.ThreadDAO;
import fr.iutinfo.linkchat.dao.UserDAO;
import fr.iutinfo.linkchat.dto.MyThread;
import fr.iutinfo.linkchat.dto.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/addUserServlet")
public class AddUserThreadServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int tno = Integer.parseInt(req.getParameter("threadId"));
        String mail = req.getParameter("mail");

        ThreadDAO threadDAO;
        UserDAO userDAO;
        User user;

        try {
            threadDAO = new ThreadDAO();
            userDAO = new UserDAO();
            user = userDAO.findByMail(mail);

            if (user != null) {

                boolean isUserInThread = threadDAO.listThreadByUserId(user.uno()).contains(threadDAO.findById(tno));

                if (!isUserInThread) {
                    threadDAO.addUserInThread(user.uno(), tno);
                }
                // Si l'utilisateur est déjà dans le thread, ne fait rien
            }
            // Redirige vers la page du thread quel que soit le cas
            resp.sendRedirect("viewThread?tno=" + tno);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

