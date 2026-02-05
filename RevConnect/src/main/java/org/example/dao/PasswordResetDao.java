package org.example.dao;

import org.example.util.DBConnection;

import java.sql.*;

public class PasswordResetDao {

    // Save reset token
    public void saveToken(int userId, String token) {

        String sql = "INSERT INTO password_reset(user_id, token) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, token);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Validate token
    public Integer validateToken(String token) {

        String sql = "SELECT user_id FROM password_reset WHERE token = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, token);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("user_id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Delete token after use
    public void deleteToken(String token) {

        String sql = "DELETE FROM password_reset WHERE token=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, token);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
