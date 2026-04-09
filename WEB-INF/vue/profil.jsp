<%@ page contentType="text/html;charset=UTF-8"%>
<%@ page import="fr.iutinfo.linkchat.dto.User" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Profil Utilisateur</title>
    <link rel="stylesheet" href="doc/css/compte.css">

        <%
            User user = (User)session.getAttribute("user");
        %>
</head>
<body>
    <a href="afficherThreadPublic" class="retour">
        <img src="doc/images/fleche.png" alt="Retour">
    </a>

    <h1>Profil</h1>

    <div class="profil">
        <p><strong>Nom :</strong> <%=user.nom()%></p>
        <p><strong>Prénom :</strong> <%=user.prenom()%></p>
        <p><strong>Pseudo :</strong> <%=user.pseudo()%></p>
        <p><strong>Email :</strong> <%=user.mail()%></p>
        <p><strong>Date de naissance :</strong> <%=user.datenaise()%></p>
    </div>

    <!-- <a href="editProfil.jsp" class="edit">Modifier Profil</a> -->
</body>
</html>