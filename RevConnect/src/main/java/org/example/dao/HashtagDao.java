package org.example.dao;

import org.example.models.Hashtag;
import org.example.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class HashtagDao {

    // CREATE HASHTAG IF NOT EXISTS
    public int createOrGetHashtagId(String tag) {

        String selectSql = "SELECT hashtag_id FROM hashtag WHERE tag = ?";
        String insertSql = "INSERT INTO hashtag(tag) VALUES(?)";

        try {
            Connection con = DBConnection.getConnection();

            // Check if hashtag exists
            PreparedStatement selectPs = con.prepareStatement(selectSql);
            selectPs.setString(1, tag);
            ResultSet rs = selectPs.executeQuery();

            if (rs.next()) {
                return rs.getInt("hashtag_id");
            }

            // Insert new hashtag
            PreparedStatement insertPs =
                    con.prepareStatement(insertSql, PreparedStatement.RETURN_GENERATED_KEYS);
            insertPs.setString(1, tag);
            insertPs.executeUpdate();

            ResultSet keys = insertPs.getGeneratedKeys();
            if (keys.next()) {
                return keys.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
}
