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
                <a href="#" id="linkchat"> Link Chat</a>
                <div class="choixThread">
                    <a href="#" id="threadPublic"> Thread Publique</a>
                    <a href="afficherThreadPrive" id="threadPrive">Creation thread</a>
                </div>
                <div>
                    <a href="afficherProfil">Profil</a>
                </div>
            </nav>
        </header>
        
        <div class="main">
            <%
            int cpt = 0;
            String col1 = "<div class=\"threadCol1\">";
            String col2 = "<div class=\"threadCol2\">";
            if(threads != null){
                for (MyThread thread : allThreads) {
                    if(!thread.priver()){
                           String temp = "<div class=\"thread\"><a href=viewThread?tno=" + thread.tno() + "><div class=\"thread_header\"><h2>" + thread.nom() + "</h2></div><div class=\"thread_description\"><p>" + thread.description() + "</p></div></a></div>";
                       if(cpt%2 == 0){
                            col1 += temp;
                            cpt++;
                       }else{
                            col2 += temp;
                            cpt++;
                       }
                    }
                }
            }

            col1 += "</div>";
            col2 += "</div>";

            out.println(col1 + col2);
            %>
        </div>
    </div>
    </main>
</body>
</html>