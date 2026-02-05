package org.example.dao;

import org.example.models.ExternalLink;
import org.example.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExternalLinkDao {

    public boolean add(ExternalLink link) {

        String sql = """
            INSERT INTO external_link
            (business_profile_id, url, description)
            VALUES (?, ?, ?)
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, link.getBusinessProfileId());
            ps.setString(2, link.getUrl());
            ps.setString(3, link.getDescription());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<ExternalLink> getByBusinessProfile(int businessProfileId) {

        List<ExternalLink> list = new ArrayList<>();

        String sql = "SELECT * FROM external_link WHERE business_profile_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, businessProfileId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ExternalLink link = new ExternalLink();
                link.setLinkId(rs.getInt("link_id"));
                link.setBusinessProfileId(businessProfileId);
                link.setUrl(rs.getString("url"));
                link.setDescription(rs.getString("description"));
                list.add(link);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
