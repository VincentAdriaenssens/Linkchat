package fr.iutinfo.linkchat.controler;

import fr.iutinfo.linkchat.dao.MessageDAO;
import fr.iutinfo.linkchat.dto.Message;
import fr.iutinfo.linkchat.dto.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Base64;

@WebServlet("/messageServlet")
@MultipartConfig
public class MessageServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User)session.getAttribute("user");

        MessageDAO messageDAO = null;
        try {
            messageDAO = new MessageDAO();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        Part imagePart = req.getPart("image");
        String base64Image = null;
        if (imagePart != null) {
            InputStream imageInputStream = imagePart.getInputStream();
            byte[] imageBytes = imageInputStream.readAllBytes();
            base64Image = Base64.getEncoder().encodeToString(imageBytes);
        }

        String expirationStr = req.getParameter("datefin");
        LocalDateTime datefin = null;

        if (expirationStr != null && !expirationStr.trim().isEmpty()) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
                datefin = LocalDateTime.parse(expirationStr, formatter);
            } catch (DateTimeParseException e) {
                System.err.println("Erreur lors du parsing de la date d'expiration: " + expirationStr);
            }
        }

        LocalDateTime currentTime = LocalDateTime.now();

        String tno = req.getParameter("threadId");
        String message = req.getParameter("message");

        if (message != null && !message.trim().isEmpty() && tno != null) {
            if (datefin != null ) {
                if (datefin.isAfter(currentTime)){
                    try {
                        messageDAO.save(new Message(messageDAO.getMaxMno() + 1, user.uno(), Integer.parseInt(tno), message, currentTime, datefin, base64Image));
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                }
            }else {
                try {
                    messageDAO.save(new Message(messageDAO.getMaxMno() + 1, user.uno(), Integer.parseInt(tno), message, currentTime, null, base64Image));
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        resp.sendRedirect("viewThread?tno=" + tno);
    }
}

