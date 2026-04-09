<%@ page import="fr.iutinfo.linkchat.dto.Message" %>
<%@ page import="fr.iutinfo.linkchat.dto.User" %>
<%@ page import="fr.iutinfo.linkchat.dto.MyThread" %>
<%@ page import="java.util.List" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Acceuil</title>
    <link rel="stylesheet" href="doc/css/threadaccueil.css">

    <%
        User user = (User)session.getAttribute("user");
        List<MyThread> threads = (List<MyThread>) request.getAttribute("threads");
        List<MyThread> allThreads = (List<MyThread>) request.getAttribute("allThreads");
    %>
</head>
<body>
    <main>
        <div id="sideBar">
            <section>
                <h4>THREAD</h4>

                <%
                    String html = "";
                    if(threads != null){
                        for (MyThread thread : threads) {
                            html += "<div class=\"sidetread\"><ul><li><a href=viewThread?tno=" + thread.tno() + "><h4>" + thread.nom() + "</h4></a></li></ul></div>";
                        }
                    }
                    out.println(html);
                %>
            </section>
        </div>
    <div id="menu">
        <header>
            <nav>
                <a href="afficherThreadPublic" id="linkchat"> Link Chat</a>
                <div class="choixThread">
                    <a href="afficherThreadPublic" id="threadPublic">Thread Publique</a>
                    <a href="#" id="threadPrive">Creation thread</a>
                </div>
                <div>
                    <a href="afficherProfil">Profil</a>
                </div>
            </nav>
        </header>
            <div class="creationthread">
                <div id="creerthread">

                    <form action="creationthreadServlet" method="get">
                        <h2>Creer un THREAD</h2>
                        <input name="nom" type="text" placeholder="Nom du Thread" required>
                        <input name="description" type="text" placeholder="Description du Thread" required>
                        <div id="check">
                            <input id="checkbox" name="priver" type="checkbox"><p>Prive</p>
                        </div>
                        <input type="submit" id="explorer"value="Valider">
                    </form>

                </div>
            </div>
        </div>
    </div>
</main>
</body>
</html>