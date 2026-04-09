package fr.iutinfo.linkchat.controler;

import fr.iutinfo.linkchat.dao.ThreadDAO;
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
import java.time.LocalDate;
import java.util.Arrays;
import java.util.UUID;

@WebServlet("/creationthreadServlet")
public class CreateThreadServlet extends HttpServlet {
    @Override
    public void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User)session.getAttribute("user");

        int uno = user.uno();
        String nomthread = req.getParameter("nom");
        String description = req.getParameter("description");
        String priverParam = req.getParameter("priver");
        boolean priver = priverParam != null && priverParam.equals("true");
        String keythread = null;

        if (priver){
            keythread = Arrays.toString(UUID.randomUUID().toString().split("-")).substring(16);
        }

        ThreadDAO threadDAO;
        try {
            threadDAO = new ThreadDAO();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        int tno = 0;
        try {
            tno = threadDAO.getNbThread()+1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            threadDAO.save(new MyThread(tno, nomthread, description, LocalDate.now(), uno, priver, keythread));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            threadDAO.addUserInThread(uno, tno);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        req.getRequestDispatcher("afficherThreadPrive").forward(req, resp);
    }
}
