package fr.iutinfo.linkchat.dao;

import fr.iutinfo.linkchat.dto.MyThread;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ThreadDAO{
    DS ds = new DS();
    private Connection con;

    public ThreadDAO() throws SQLException {
        ds = new DS();
    }

    public int getNbThread() throws SQLException {
        con = ds.createConnection();
        int res = 0;

        try {
            String query = "SELECT MAX(tno) FROM thread";
            PreparedStatement ps = this.con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                res = rs.getInt(1);
                if (rs.wasNull()) {
                    res = 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Erreur getNbThread: " + e.getMessage());
        } finally {
            con.close();
        }

        return res;
    }

    public List<MyThread> findAll() throws SQLException {
        con = ds.createConnection();
        List<MyThread> res = new ArrayList<>();

        try{
            String query = "select * from thread";
            PreparedStatement ps = this.con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                res.add(new MyThread(rs.getInt(1), rs.getString(2), rs.getString(3),rs.getDate(4).toLocalDate(), rs.getInt(5), rs.getBoolean(6), rs.getString(7)));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        con.close();
        return res;
    }

    public MyThread findById(int i) throws SQLException {
        con = ds.createConnection();
        MyThread thread = null;

        try{
            String query = "select * from thread where tno =?";
            PreparedStatement ps = this.con.prepareStatement(query);
            ps.setInt(1, i);
            ResultSet rs = ps.executeQuery();
            rs.next();

            thread = new MyThread(rs.getInt(1), rs.getString(2), rs.getString(3),rs.getDate(4).toLocalDate(), rs.getInt(5), rs.getBoolean(6), rs.getString(7));
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

        con.close();
        return thread;
    }

    public List<MyThread> listThreadByUserId(int uno) throws SQLException {
        con = ds.createConnection();
        List<MyThread> threads = new ArrayList<>();

        try{
            String query = "select tno, nomthread, description, datecreation, t.uno, priver, keyThread from thread AS t JOIN suivre AS s USING (tno) WHERE s.uno = ?";
            PreparedStatement ps = this.con.prepareStatement(query);
            ps.setInt(1, uno);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                threads.add(new MyThread(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDate(4).toLocalDate(), rs.getInt(5), rs.getBoolean(6), rs.getString(7)));
            }
        }catch(SQLException e){
            System.out.println("listThread" + e.getMessage());
        }

        con.close();
        return threads;
    }

    public void addUserInThread(int uno, int tno) throws SQLException {
        con = ds.createConnection();

        try {
            String query = "insert into suivre(uno, tno) values(?, ?)";
            PreparedStatement stmt = this.con.prepareStatement(query);
            stmt.setInt(1, uno);
            stmt.setInt(2, tno);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        con.close();
    }

    public void save(MyThread thread) throws SQLException {
        con = ds.createConnection();

        try{
            String query = "insert into thread (tno, nomthread, description, datecreation, uno, priver, keyThread) values (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = this.con.prepareStatement(query);
            stmt.setInt(1, thread.tno());
            stmt.setString(2, thread.nom());
            stmt.setString(3, thread.description());
            stmt.setDate(4, Date.valueOf(thread.dateCreation()));
            stmt.setInt(5, thread.uno());
            stmt.setBoolean(6, thread.priver());
            stmt.setString(7, thread.keyThread());
            stmt.executeUpdate();
        }catch (SQLException e){
            System.err.println(e.getMessage());
        }

        con.close();
    }
}
