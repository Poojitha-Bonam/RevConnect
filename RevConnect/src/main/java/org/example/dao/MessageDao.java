package org.example.dao;

import org.example.models.Message;
import org.example.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageDao {

    // =====================================
    // SEND MESSAGE
    // =====================================
    public boolean sendMessage(Message msg) {

        String sql = """
            INSERT INTO message(sender_id, receiver_id, message_text, is_read)
            VALUES (?, ?, ?, false)
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, msg.getSenderId());
            ps.setInt(2, msg.getReceiverId());
            ps.setString(3, msg.getMessageText());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // =====================================
    // VIEW INBOX
    // =====================================
    public List<Message> getInbox(int userId) {

        List<Message> list = new ArrayList<>();

        String sql = """
            SELECT * FROM message
            WHERE receiver_id = ?
            ORDER BY sent_at DESC
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Message m = new Message();
                m.setMessageId(rs.getInt("message_id"));
                m.setSenderId(rs.getInt("sender_id"));
                m.setReceiverId(rs.getInt("receiver_id"));
                m.setMessageText(rs.getString("message_text"));
                m.setRead(rs.getBoolean("is_read"));
                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // =====================================
    // MARK READ / UNREAD  FIX
    // =====================================
    public boolean updateReadStatus(int messageId, boolean read) {

        String sql = "UPDATE message SET is_read=? WHERE message_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, read);
            ps.setInt(2, messageId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // =====================================
    // DELETE MESSAGE (sender or receiver)
    // =====================================
    public boolean deleteMessage(int messageId, int userId) {

        String sql = """
            DELETE FROM message
            WHERE message_id = ?
              AND (sender_id = ? OR receiver_id = ?)
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, messageId);
            ps.setInt(2, userId);
            ps.setInt(3, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // =====================================
    // CHAT HISTORY BETWEEN TWO USERS
    // =====================================
    public List<Message> getChatHistory(int user1, int user2) {

        List<Message> list = new ArrayList<>();

        String sql = """
            SELECT * FROM message
            WHERE (sender_id = ? AND receiver_id = ?)
               OR (sender_id = ? AND receiver_id = ?)
            ORDER BY sent_at
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, user1);
            ps.setInt(2, user2);
            ps.setInt(3, user2);
            ps.setInt(4, user1);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Message m = new Message();
                m.setMessageId(rs.getInt("message_id"));
                m.setSenderId(rs.getInt("sender_id"));
                m.setReceiverId(rs.getInt("receiver_id"));
                m.setMessageText(rs.getString("message_text"));
                m.setRead(rs.getBoolean("is_read"));
                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
