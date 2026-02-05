package org.example.service;

import org.example.models.Post;
import org.example.models.UserRole;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PostServiceTest {

    private final PostService postService = new PostService();
    private final AuthService authService = new AuthService();

    @Test
    void testCreateAndFetchPost() {

        String unique = String.valueOf(System.currentTimeMillis());
        authService.register(
                unique + "@gmail.com",
                "postuser_" + unique,
                "Pass@123",
                UserRole.PERSONAL
        );

        Post post = new Post();
        post.setUserId(
                authService.login("postuser_" + unique, "Pass@123").getId()
        );
        post.setContent("Hello test post");

        assertTrue(postService.createPost(post));

        List<Post> posts = postService.getMyPosts(post.getUserId());
        assertFalse(posts.isEmpty());
    }

    @Test
    void testRepost() {

        String unique = String.valueOf(System.currentTimeMillis());

        authService.register(
                unique + "@gmail.com",
                "reposter_" + unique,
                "Pass@123",
                UserRole.PERSONAL
        );

        int userId =
                authService.login("reposter_" + unique, "Pass@123").getId();

        Post post = new Post();
        post.setUserId(userId);
        post.setContent("Original post");

        assertTrue(postService.createPost(post));

        int originalPostId = postService.getLastInsertedPostId();

        assertTrue(postService.repost(originalPostId, userId));
    }
}
