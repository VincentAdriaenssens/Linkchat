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
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/Authent")
public class Authentification extends HttpServlet {
    @Override
    public void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ThreadDAO threadDAO = null;
        try {
            threadDAO = new ThreadDAO();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String pseudo = req.getParameter("pseudo");
        String mdp = req.getParameter("mdp");

        UserDAO userDao;
        try {
            userDao = new UserDAO();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        try {
            if (userDao.pseudoExist(pseudo)){
                User user = userDao.findByPseudo(pseudo);

                HttpSession session = req.getSession(true);
                session.setAttribute("user", user);

                List<MyThread> threads = threadDAO.listThreadByUserId(user.uno());
                List<MyThread> allThreads = threadDAO.findAll();

                req.setAttribute("threads",threads);
                req.setAttribute("allThreads",allThreads);

                session.setMaxInactiveInterval(1800);

                req.getRequestDispatcher("WEB-INF/vue/thread_public.jsp").forward(req, resp);
            } else {
                req.setAttribute("Auth", "Erreur mauvais pseudo ou mot de passe");
                req.getRequestDispatcher("login.html").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
