package fr.iutinfo.linkchat.dao;

import fr.iutinfo.linkchat.dto.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    DS ds = new DS();
    private Connection con;

    public UserDAO() throws SQLException {
        ds = new DS();
    }

    public User findUserByMmo(int i) throws SQLException {
        con = ds.createConnection();
        User user = null;

        try{
            String query = "select * from users AS u join messages AS m USING (uno) where m.mno =?";
            PreparedStatement ps = this.con.prepareStatement(query);
            ps.setInt(1, i);
            ResultSet rs = ps.executeQuery();
            rs.next();

            user = new User(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getDate(5).toLocalDate(), rs.getString(6), rs.getString(7));
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

        con.close();
        return user;
    }

    public int getMaxUno() throws SQLException {
        con = ds.createConnection();
        int res = -1;

        try{
            String query = "SELECT max(uno) AS max_uno FROM users";
            PreparedStatement ps = this.con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            if (rs.next()){
                res = rs.getInt(1);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

        con.close();
        return res;
    }

    public boolean mailExist(String mail) throws SQLException {
        con = ds.createConnection();
        boolean res = false;

        try{
            String query = "select * from users where mail=?";
            PreparedStatement ps = this.con.prepareStatement(query);
            ps.setString(1, mail);
            ResultSet rs = ps.executeQuery();

            if (rs.next()){
                res = true;
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

        con.close();
        return res;
    }

    public boolean pseudoExist(String pseudo) throws SQLException {
        con = ds.createConnection();
        boolean res = false;

        try{
            String query = "select * from users where pseudo=?";
            PreparedStatement ps = this.con.prepareStatement(query);
            ps.setString(1, pseudo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()){
                res = true;
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

        con.close();
        return res;
    }

    public List<User> findAll() throws SQLException {
        con = ds.createConnection();
        List<User> res = new ArrayList<>();

        try{
            String query = "select * from users";
            PreparedStatement ps = this.con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                res.add(new User(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getDate(5).toLocalDate(), rs.getString(6), rs.getString(7)));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        con.close();
        return res;
    }

    public List<User> findAllByThread(int tno) throws SQLException {
        con = ds.createConnection();
        List<User> res = new ArrayList<>();

        try{
            String query = "SELECT u.uno, u.nom, u.prenom, u.mail, u.datenaiss, u.pseudo, u.mdp FROM suivre s JOIN users u ON s.uno = u.uno WHERE s.tno = ?";
            PreparedStatement ps = this.con.prepareStatement(query);
            ps.setInt(1, tno);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                res.add(new User(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getDate(5).toLocalDate(), rs.getString(6), rs.getString(7)));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        con.close();
        return res;
    }

    public User findById(int i) throws SQLException {
        con = ds.createConnection();
        User user = null;

        try{
            String query = "select * from users where uno =?";
            PreparedStatement ps = this.con.prepareStatement(query);
            ps.setInt(1, i);
            ResultSet rs = ps.executeQuery();
            rs.next();

            user = new User(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getDate(5).toLocalDate(), rs.getString(6), rs.getString(7));
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

        con.close();
        return user;
    }

    public User findByPseudo(String pseudo) throws SQLException {
        con = ds.createConnection();
        User user = null;

        try{
            String query = "select * from users where pseudo=?";
            PreparedStatement ps = this.con.prepareStatement(query);
            ps.setString(1, pseudo);
            ResultSet rs = ps.executeQuery();
            rs.next();

            user = new User(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getDate(5).toLocalDate(), rs.getString(6), rs.getString(7));
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

        con.close();
        return user;
    }

    public User findByMail(String mail) throws SQLException {
        con = ds.createConnection();
        User user = null;

        try{
            String query = "select * from users where mail =?";
            PreparedStatement ps = this.con.prepareStatement(query);
            ps.setString(1, mail);
            ResultSet rs = ps.executeQuery();
            rs.next();

            user = new User(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getDate(5).toLocalDate(), rs.getString(6), rs.getString(7));
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

        con.close();
        return user;
    }

    public void save(User user) throws SQLException {
        con = ds.createConnection();

        try{
            String query = "insert into users (uno, nom, prenom, mail, datenaiss, pseudo, mdp) values (?, ?, ?, ?, ?, ?, ?);";
            PreparedStatement stmt = this.con.prepareStatement(query);
            stmt.setInt(1, user.uno());
            stmt.setString(2, user.nom());
            stmt.setString(3, user.prenom());
            stmt.setString(4, user.mail());
            stmt.setDate(5, Date.valueOf(user.datenaise()));
            stmt.setString(6, user.pseudo());
            stmt.setString(7, user.mdp());
            stmt.executeUpdate();
        }catch (SQLException e){
            System.err.println(e.getMessage());
        }

        con.close();
    }
}
