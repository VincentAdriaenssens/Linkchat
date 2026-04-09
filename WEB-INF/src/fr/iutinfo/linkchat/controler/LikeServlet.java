package fr.iutinfo.linkchat.controler;

import fr.iutinfo.linkchat.dao.MessageDAO;
import fr.iutinfo.linkchat.dto.Reaction;
import fr.iutinfo.linkchat.dto.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/likeServlet")
@MultipartConfig
public class LikeServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User)session.getAttribute("user");
        int tno = Integer.parseInt(req.getParameter("tno"));
        int mno = Integer.parseInt(req.getParameter("mno"));

        Reaction reaction = new Reaction(user.uno(), mno);

        MessageDAO messageDAO = null;
        try {
            messageDAO = new MessageDAO();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            if (messageDAO.userLikeMessage(user.uno(), mno)){
                messageDAO.unlikeMessage(reaction);
            }else {
                messageDAO.likeMessage(reaction);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        req.setAttribute("tno", tno);

        req.getRequestDispatcher("/viewThread").forward(req, resp);
    }
}

