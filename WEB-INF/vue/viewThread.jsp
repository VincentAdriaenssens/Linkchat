<%@ page import="fr.iutinfo.linkchat.dto.Message" %>
<%@ page import="fr.iutinfo.linkchat.dto.User" %>
<%@ page import="fr.iutinfo.linkchat.dto.MyThread" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.time.LocalDateTime" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <%
        User user = (User)session.getAttribute("user");
        MyThread myThread = (MyThread) request.getAttribute("thread");
        List<MyThread> threads = (List<MyThread>) request.getAttribute("threads");
        List<Message> messages = (List<Message>) request.getAttribute("messages");
        List<User> users = (List<User>) request.getAttribute("users");
        HashMap<Message, User> author = (HashMap<Message, User>) request.getAttribute("author");
        List<Message> likedMessage = (List<Message>)request.getAttribute("likedMessage");
    %>

    <meta charset="UTF-8">
    <title><%=myThread.nom()%></title>
    <link rel="stylesheet" href="doc/css/thread.css">
</head>
<body>
<main>


    <div class="threads">
        <header>
            <a href="afficherThreadPublic" class="retour"><img src="doc/images/fleche.png" alt="Retour"></a>
        </header>

        <h3>Threads</h3>
        <%
            // Affichage des threads
            if(threads != null){
                for (MyThread thread : threads) {
                    if (!thread.equals(myThread)) {
            %>
            <div class="thread">
                <p><%= thread.priver() ? "(Privé)" : "(Publique)" %><strong><a href=viewThread?tno=<%=thread.tno()%>><%= thread.nom() %></a>:</strong> <%= thread.dateCreation() %></p>
            </div>
            <%
                    }
                }
            }
        %>
    </div>

    <div class="chat">
        <h3>Messages</h3>
        <%
            for (Message message : messages) {
                boolean isLiked = likedMessage != null && likedMessage.contains(message);
                LocalDateTime expDate = message.dateFin();
                int mno = message.mno();

                String messageContent = message.contenue();
                String imageBase64 = message.image();
        %>
            <div class="message">
                <p><strong><%= author.get(message).pseudo() %></strong> (<%= message.dateCreation() %>)</p>
                <br>
                <p><%= messageContent %></p>

                <%
                    if (imageBase64 != null && !imageBase64.isEmpty()) {
                %>
                <img class="messageimage" src="data:image/png;base64,<%= imageBase64 %>" alt="Image dans le message"/>
                <%
                    }
                %>
                <form action="likeServlet" method="get">
                    <input type="hidden" name="tno" value="<%= myThread.tno() %>">
                    <input type="hidden" name="mno" value="<%= message.mno() %>">

                    <label for="like">
                        <% if (isLiked) { %>
                            <img src="doc/images/like.png" alt="Like">
                        <% } else { %>
                            <img src="doc/images/like_vide.png" alt="UnLike">
                        <% } %>
                    </label>
                    <input type="submit" id="like" hidden>
                </form>
            </div>
        <%
            }
        %>


        <div id="envoiemessage">
            <form action="messageServlet" method="post" enctype="multipart/form-data">
                <input type="hidden" name="threadId" value="<%= myThread.tno() %>">

                <!-- Image de téléchargement -->
                <label for="file-upload">
                    <img src="doc/images/upload.png" alt="Uploader une image" style="cursor: pointer;">
                </label>
                <input type="file" id="file-upload" alt="Uploader une image" name="image" accept="image/png, image/jpeg, image/jpg, image/gif, image/webp, image/svg+xml, image/bmp, image/tiff, image/heif, image/heic, image/avif" style="display: none;">

                <!-- Textarea -->
                <textarea name="message" rows="2" required></textarea>

                <!-- Date d'expiration -->
                <label for="expiration"></label>
                <input type="datetime-local" name="datefin" id="expiration">

                <!-- Bouton de soumission -->
                <label for="envoie">
                    <img src="doc/images/send.png" alt="Envoyer" style="cursor: pointer;">
                </label>
                <input id="envoie" type="submit" style="display: none;">
            </form>
        </div>

    </div>

    <div class="users">
        <h3>Utilisateurs</h3>
        <%
            if(user.uno() == myThread.uno()){
        %>
            <form action="addUserServlet" method="post">
                <input type="hidden" name="threadId" value="<%= myThread.tno() %>">
                <input type="hidden" name="traitement" value="addUser">
                <input type="email" name="mail" required>
                <input type="submit">
            </form>
        <%
            }

            // Affichage des utilisateurs
            for (User userL : users) {
        %>
        <div class="user">
            <p><%= userL.pseudo() %></p>
        </div>
        <%
            }
        %>
    </div>
    <script>
        window.onload = function() {
            const chatContainer = document.querySelector('.chat');
            chatContainer.scrollTop = chatContainer.scrollHeight;
        };
    </script>
    
</main> 
</body>
</html>
