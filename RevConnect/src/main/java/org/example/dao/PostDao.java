package org.example.dao;

import org.example.models.Post;
import org.example.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostDao {

    // CREATE POST
    public boolean createPost(Post post) {

        String sql = "INSERT INTO post(user_id, content) VALUES (?,?)";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, post.getUserId());
            ps.setString(2, post.getContent());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // VIEW MY POSTS
    public List<Post> getPostsByUserId(int userId) {

        List<Post> posts = new ArrayList<>();
        String sql = "SELECT * FROM post WHERE user_id=? ORDER BY created_at DESC";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Post post = new Post();
                post.setPostId(rs.getInt("post_id"));
                post.setUserId(rs.getInt("user_id"));
                post.setContent(rs.getString("content"));
                post.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                posts.add(post);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return posts;
    }

    // VIEW FEED (ALL POSTS)
    public List<Post> getAllPosts() {

        List<Post> posts = new ArrayList<>();
        String sql = "SELECT * FROM post ORDER BY created_at DESC";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Post post = new Post();
                post.setPostId(rs.getInt("post_id"));
                post.setUserId(rs.getInt("user_id"));
                post.setContent(rs.getString("content"));
                post.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                posts.add(post);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return posts;
    }

    // UPDATE POST
    public boolean updatePost(int postId, String content) {

        String sql = "UPDATE post SET content=?, updated_at=NOW() WHERE post_id=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, content);
            ps.setInt(2, postId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public int getLastInsertedPostId() {

        String sql = "SELECT LAST_INSERT_ID()";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
    public List<Post> getPostsByHashtag(String tag) {

        List<Post> posts = new ArrayList<>();

        String sql = """
        SELECT p.*
        FROM post p
        JOIN post_hashtag ph ON p.post_id = ph.post_id
        JOIN hashtag h ON ph.hashtag_id = h.hashtag_id
        WHERE h.tag = ?
        ORDER BY p.created_at DESC
    """;

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tag);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Post post = new Post();
                post.setPostId(rs.getInt("post_id"));
                post.setUserId(rs.getInt("user_id"));
                post.setContent(rs.getString("content"));
                posts.add(post);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return posts;
    }
    public List<Post> getFeedForUser(int userId) {

        List<Post> posts = new ArrayList<>();

        String sql = """
        SELECT DISTINCT p.*
        FROM post p
        LEFT JOIN connection c
            ON (c.sender_id = ? AND c.receiver_id = p.user_id AND c.status = 'ACCEPTED')
            OR (c.receiver_id = ? AND c.sender_id = p.user_id AND c.status = 'ACCEPTED')
        LEFT JOIN follow f
            ON f.follower_id = ? AND f.following_id = p.user_id
        WHERE p.user_id = ?
           OR c.connection_id IS NOT NULL
           OR f.follow_id IS NOT NULL
        ORDER BY p.created_at DESC
    """;

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, userId);
            ps.setInt(3, userId);
            ps.setInt(4, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Post post = new Post();
                post.setPostId(rs.getInt("post_id"));
                post.setUserId(rs.getInt("user_id"));
                post.setContent(rs.getString("content"));
                post.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                posts.add(post);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return posts;
    }
    public Post getPostById(int postId) {

        String sql = "SELECT * FROM post WHERE post_id = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, postId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Post post = new Post();
                post.setPostId(rs.getInt("post_id"));
                post.setUserId(rs.getInt("user_id"));
                post.setContent(rs.getString("content"));
                return post;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }





    // DELETE POST
    public boolean deletePost(int postId) {

        String sql = "DELETE FROM post WHERE post_id=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, postId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public int getPostOwnerId(int postId) {

        String sql = "SELECT user_id FROM post WHERE post_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, postId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("user_id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
}
