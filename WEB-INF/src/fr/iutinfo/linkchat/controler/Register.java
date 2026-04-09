package fr.iutinfo.linkchat.controler;

import fr.iutinfo.linkchat.dao.UserDAO;
import fr.iutinfo.linkchat.dto.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

@WebServlet("/Register")
public class Register extends HttpServlet {
    @Override
    public void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nom = req.getParameter("nom");
        String prenom = req.getParameter("prenom");
        String mail = req.getParameter("mail");
        String datenaiss = req.getParameter("datnaiss");
        String pseudo = req.getParameter("pseudo");
        String mdp = req.getParameter("mdp");

        UserDAO userDao;
        try {
            userDao = new UserDAO();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            if (userDao.mailExist(mail)){
                req.setAttribute("Erreur", "Mail déja connu");
                req.getRequestDispatcher("compte.html").forward(req, resp);
            }else if (userDao.pseudoExist(pseudo)){
                req.setAttribute("Erreur", "Pseudo déja connu");
                req.getRequestDispatcher("compte.html").forward(req, resp);
            }else {
                userDao.save(new User(userDao.getMaxUno()+1, nom, prenom, mail, LocalDate.parse(datenaiss), pseudo, mdp));
                resp.sendRedirect("login.html");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
