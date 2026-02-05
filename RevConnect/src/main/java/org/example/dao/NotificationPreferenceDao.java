package org.example.dao;

import org.example.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class NotificationPreferenceDao {
    public boolean create(int userId, String type, boolean enabled) {
        String sql = """
        INSERT INTO notification_preference (user_id, type, is_enabled)
        VALUES (?, ?, ?)
    """;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, type);
            ps.setBoolean(3, enabled);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }


    public boolean isEnabled(int userId, String type) {

        String sql = "SELECT is_enabled FROM notification_preference WHERE user_id=? AND type=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, type);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getBoolean("is_enabled");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return true; // default enabled
    }

    public boolean updatePreference(int userId, String type, boolean enabled) {

        String sql = """
            INSERT INTO notification_preference(user_id, type, is_enabled)
            VALUES (?,?,?)
            ON DUPLICATE KEY UPDATE is_enabled=?
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, type);
            ps.setBoolean(3, enabled);
            ps.setBoolean(4, enabled);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}

