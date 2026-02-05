package org.example.dao;

import org.example.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FollowDao {

    public boolean follow(int followerId, int followingId) {
        String sql = "INSERT INTO follow(follower_id, following_id) VALUES (?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, followerId);
            ps.setInt(2, followingId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean unfollow(int followerId, int followingId) {
        String sql = "DELETE FROM follow WHERE follower_id=? AND following_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, followerId);
            ps.setInt(2, followingId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Integer> getFollowers(int userId) {
        List<Integer> list = new ArrayList<>();
        String sql = "SELECT follower_id FROM follow WHERE following_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(rs.getInt(1));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Integer> getFollowing(int userId) {
        List<Integer> list = new ArrayList<>();
        String sql = "SELECT following_id FROM follow WHERE follower_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(rs.getInt(1));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
