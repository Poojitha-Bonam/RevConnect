package org.example.dao;

import org.example.models.BusinessProfile;
import org.example.util.DBConnection;

import java.sql.*;

public class BusinessProfileDao {

    public boolean create(BusinessProfile bp) {

        String sql = """
            INSERT INTO business_profile
            (user_id, business_name, category, industry,
             business_address, contact_info, business_hours)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bp.getUserId());
            ps.setString(2, bp.getBusinessName());
            ps.setString(3, bp.getCategory());
            ps.setString(4, bp.getIndustry());
            ps.setString(5, bp.getBusinessAddress());
            ps.setString(6, bp.getContactInfo());
            ps.setString(7, bp.getBusinessHours());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public BusinessProfile getByUserId(int userId) {

        String sql = "SELECT * FROM business_profile WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                BusinessProfile bp = new BusinessProfile();
                bp.setBusinessProfileId(rs.getInt("business_profile_id"));
                bp.setUserId(userId);
                bp.setBusinessName(rs.getString("business_name"));
                bp.setCategory(rs.getString("category"));
                bp.setIndustry(rs.getString("industry"));
                bp.setBusinessAddress(rs.getString("business_address"));
                bp.setContactInfo(rs.getString("contact_info"));
                bp.setBusinessHours(rs.getString("business_hours"));
                return bp;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
