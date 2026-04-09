package fr.iutinfo.linkchat.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DS {
    String url = "jdbc:postgresql://psqlserv/but2"; /*Emplacement à modiier: url de la base de donnée*/
    String name = "yaniselkhabbouzietu"; /*Emplacement à modiier: identifiant de la base de donnée*/
    String pwd = "moi"; /*Emplacement à modiier: mdp de la base de donnée*/
    String pilote = "org.postgresql.Driver";

    public DS(){
        try{
            Class.forName(pilote);
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
    }

    public Connection createConnection() throws SQLException {
        Connection con = DriverManager.getConnection(url, name, pwd);
        return con;
    }
}
