package fr.iutinfo.linkchat.dao;

import fr.iutinfo.linkchat.dto.Message;
import fr.iutinfo.linkchat.dto.Reaction;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {
    private Connection con;
    DS ds = new DS();

    public MessageDAO() throws SQLException {
        ds = new DS();
    }

    public List<Message> findAll() throws SQLException {
        con = ds.createConnection();
        List<Message> res = new ArrayList<>();

        try{
            String query = "select * from messages";
            PreparedStatement ps = this.con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()){
                res.add(new Message(rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getString(4), rs.getTimestamp(5).toLocalDateTime(), rs.getTimestamp(6).toLocalDateTime(), rs.getString(7)));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        con.close();
        return res;
    }

    public List<Message> findAllByThread(int threadId) throws SQLException {
        con = ds.createConnection();
        List<Message> messages = new ArrayList<>();
        String query = "SELECT * FROM messages WHERE tno = ?";

        try{
             PreparedStatement stmt = this.con.prepareStatement(query);

            stmt.setInt(1, threadId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int mno = rs.getInt(1);
                int uno = rs.getInt(2);
                int tno = rs.getInt(3);
                String message = rs.getString(4);
                LocalDateTime dateCreation = rs.getTimestamp(5).toLocalDateTime();

                LocalDateTime dateFin = null;
                if (rs.getTimestamp(6) != null){
                    dateFin = rs.getTimestamp(6).toLocalDateTime();
                }

                String image = null;
                if (rs.getString(7) != null){
                    image = rs.getString(7);
                }

                Message msg = new Message(mno, uno, tno, message, dateCreation, dateFin, image);
                messages.add(msg);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        con.close();
        return messages;
    }

    public Message findById(int i) throws SQLException {
        con = ds.createConnection();
        Message message = null;

        try{
            String query = "select * from messages where mno =?";
            PreparedStatement ps = this.con.prepareStatement(query);
            ps.setInt(1, i);
            ResultSet rs = ps.executeQuery();
            rs.next();

            message = new Message(rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getString(4), rs.getTimestamp(5).toLocalDateTime(), rs.getTimestamp(6).toLocalDateTime(), rs.getString(7));
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

        con.close();
        return message;
    }

    public int getMaxMno() throws SQLException {
        con = ds.createConnection();
        int res = -1;

        try{
            String query = "SELECT max(mno) FROM messages";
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

    public int getLikeByMno(int mno) throws SQLException {
        con = ds.createConnection();
        int res = -1;

        try{
            String query = "SELECT count(uno) FROM reaction WHERE reaction = true AND mno = ? GROUP BY mno";
            PreparedStatement ps = this.con.prepareStatement(query);
            ps.setInt(1, mno);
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

    public boolean userLikeMessage(int uno, int mno) throws SQLException {
        con = ds.createConnection();
        String query = "SELECT * FROM reaction WHERE uno = ? AND mno = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, uno);
        ps.setInt(2, mno);
        ResultSet rs = ps.executeQuery();

        con.close();
        return rs.next();
    }


    public void likeMessage(Reaction reaction) throws SQLException {
        con = ds.createConnection();

        try{
            String query = "insert into reaction (uno, mno) values (?, ?);";
            PreparedStatement stmt = this.con.prepareStatement(query);
            stmt.setInt(1, reaction.uno());
            stmt.setInt(2, reaction.mno());
            stmt.executeUpdate();
        }catch (SQLException e){
            System.err.println(e.getMessage());
        }

        con.close();
    }

    public boolean unlikeMessage(Reaction reaction) throws SQLException {
        con = ds.createConnection();

        String query = "DELETE FROM reaction WHERE uno = ? AND mno = ?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, reaction.uno());
        ps.setInt(2, reaction.mno());
        int rowsDeleted = ps.executeUpdate();

        con.close();
        return rowsDeleted > 0;
    }

    public void save(Message message) throws SQLException {
        con = ds.createConnection();

        try {
            String query = "insert into messages (mno, uno, tno, contenue, datecreation, datefin, image) values (?, ?, ?, ?, ?, ?, ?);";
            PreparedStatement stmt = this.con.prepareStatement(query);
            stmt.setInt(1, message.mno());
            stmt.setInt(2, message.uno());
            stmt.setInt(3, message.tno());
            stmt.setString(4, message.contenue());
            stmt.setTimestamp(5, Timestamp.valueOf(message.dateCreation()));
            if (message.dateFin() == null) {
                stmt.setTimestamp(6, null);
            } else {
                stmt.setTimestamp(6, Timestamp.valueOf(message.dateFin()));
            }
            stmt.setString(7, message.image());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            if (con != null) {
                con.close();
            }
        }
    }
}
