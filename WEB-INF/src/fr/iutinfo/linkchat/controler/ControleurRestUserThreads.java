package fr.iutinfo.linkchat.controler;

import com.fasterxml.jackson.databind.ObjectMapper;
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
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/userthreads/*")
public class ControleurRestUserThreads extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UserDAO userDAO = new UserDAO();
    private final ThreadDAO threadDAO = new ThreadDAO();
    private final MessageDAO messageDAO = new MessageDAO();

    public ControleurRestUserThreads() throws SQLException {
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("application/json;charset=UTF-8");
        PrintWriter out = res.getWriter();

        String pathInfo = req.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID utilisateur manquant");
            return;
        }

        try {
            int uno = Integer.parseInt(pathInfo.substring(1));

            User user = userDAO.findById(uno);
            if (user == null) {
                res.sendError(HttpServletResponse.SC_NOT_FOUND, "Utilisateur non trouvé");
                return;
            }

            List<MyThread> threads = threadDAO.listThreadByUserId(uno);

            Map<Integer, List<Message>> messagesByThread = new HashMap<>();
            for (MyThread thread : threads) {
                List<Message> messages = messageDAO.findAllByThread(thread.tno());
                messagesByThread.put(thread.tno(), messages);
            }

            Map<String, Object> jsonResponse = new HashMap<>();
            jsonResponse.put("user", user);
            jsonResponse.put("threads", threads);
            jsonResponse.put("messagesByThread", messagesByThread);

            out.println(objectMapper.writeValueAsString(jsonResponse));
        } catch (NumberFormatException e) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID utilisateur invalide");
        } catch (SQLException e) {
            res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erreur SQL");
        }

        out.close();
    }
}
