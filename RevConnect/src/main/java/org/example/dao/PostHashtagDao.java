package org.example.dao;

import org.example.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PostHashtagDao {

    // LINK POST WITH HASHTAG
    public void addHashtagToPost(int postId, int hashtagId) {

        String sql = "INSERT INTO post_hashtag(post_id, hashtag_id) VALUES(?, ?)";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, postId);
            ps.setInt(2, hashtagId);
            ps.executeUpdate();

        } catch (Exception e) {
            // Ignore duplicate entries
        }
    }
}