package org.example.dao;

import org.example.models.Profile;
import org.example.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProfileDao {

    // ---------------- CREATE PROFILE ----------------
    public boolean createProfile(Profile profile) {

        String sql = "INSERT INTO profile " +
                "(user_id, name, bio, location, profile_picture_path, website_link) " +
                "VALUES (?,?,?,?,?,?)";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, profile.getUserId());
            ps.setString(2, profile.getName());
            ps.setString(3, profile.getBio());
            ps.setString(4, profile.getLocation());
            ps.setString(5, profile.getProfilePicturePath());
            ps.setString(6, profile.getWebsiteLink());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ---------------- VIEW PROFILE (OWN / OTHER USERS) ----------------
    public Profile getProfileByUserId(int userId) {

        String sql = "SELECT * FROM profile WHERE user_id = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Profile profile = new Profile();
                profile.setProfileId(rs.getInt("profile_id"));
                profile.setUserId(rs.getInt("user_id"));
                profile.setName(rs.getString("name"));
                profile.setBio(rs.getString("bio"));
                profile.setLocation(rs.getString("location"));
                profile.setProfilePicturePath(rs.getString("profile_picture_path"));
                profile.setWebsiteLink(rs.getString("website_link"));
                return profile;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // profile not found
    }

    // ---------------- UPDATE PROFILE ----------------
    public boolean updateProfile(Profile profile) {

        String sql = "UPDATE profile SET " +
                "name = ?, bio = ?, location = ?, profile_picture_path = ?, website_link = ? " +
                "WHERE user_id = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, profile.getName());
            ps.setString(2, profile.getBio());
            ps.setString(3, profile.getLocation());
            ps.setString(4, profile.getProfilePicturePath());
            ps.setString(5, profile.getWebsiteLink());
            ps.setInt(6, profile.getUserId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
