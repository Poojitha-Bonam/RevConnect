package org.example.dao;

import org.example.models.UserConnection;
import org.example.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ConnectionDao {

    public boolean sendRequest(int senderId, int receiverId) {

        String sql = "INSERT INTO connections(sender_id, receiver_id, status) VALUES (?, ?, 'PENDING')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, senderId);
            ps.setInt(2, receiverId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<UserConnection> getPendingRequests(int userId) {

        List<UserConnection> list = new ArrayList<>();
        String sql = "SELECT * FROM connections WHERE receiver_id=? AND status='PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                UserConnection c = new UserConnection();
                c.setConnectionId(rs.getInt("connection_id"));
                c.setSenderId(rs.getInt("sender_id"));
                c.setReceiverId(rs.getInt("receiver_id"));
                c.setStatus(rs.getString("status"));
                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateStatus(int connectionId, String status) {

        String sql = "UPDATE connections SET status=? WHERE connection_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, connectionId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<UserConnection> getConnections(int userId) {

        List<UserConnection> list = new ArrayList<>();
        String sql = """
            SELECT * FROM connections
            WHERE (sender_id=? OR receiver_id=?)
              AND status='ACCEPTED'
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                UserConnection c = new UserConnection();
                c.setConnectionId(rs.getInt("connection_id"));
                c.setSenderId(rs.getInt("sender_id"));
                c.setReceiverId(rs.getInt("receiver_id"));
                c.setStatus(rs.getString("status"));
                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean removeConnection(int connectionId) {

        String sql = "DELETE FROM connections WHERE connection_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, connectionId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isBlocked(int user1, int user2) {
        String sql = """
        SELECT is_blocked FROM connection
        WHERE (sender_id=? AND receiver_id=?)
           OR (sender_id=? AND receiver_id=?)
    """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, user1);
            ps.setInt(2, user2);
            ps.setInt(3, user2);
            ps.setInt(4, user1);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getBoolean("is_blocked");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean blockUser(int userId, int targetId) {
        String sql = "UPDATE connection SET is_blocked=true WHERE sender_id=? AND receiver_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, targetId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
