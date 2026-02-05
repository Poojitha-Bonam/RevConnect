package org.example.controller;

import org.example.models.Post;
import org.example.service.PostService;
import org.example.dao.HashtagDao;
import org.example.dao.PostHashtagDao;


import java.util.List;
import java.util.Scanner;

public class PostController {

    private Scanner scanner = new Scanner(System.in);
    private PostService postService = new PostService();
    private HashtagDao hashtagDao = new HashtagDao();
    private PostHashtagDao postHashtagDao = new PostHashtagDao();


    public void createPost(int userId) {

        System.out.print("Enter post content: ");
        String content = scanner.nextLine();

        System.out.print("Enter hashtags (comma separated, without #): ");
        String hashtagInput = scanner.nextLine();

        Post post = new Post();
        post.setUserId(userId);
        post.setContent(content);

        if (postService.createPost(post)) {
            int postId = postService.getLastInsertedPostId();
            String[] tags = hashtagInput.split(",");
            for (String tag : tags) {
                tag = tag.trim().toLowerCase();
                int hashtagId = hashtagDao.createOrGetHashtagId(tag);
                postHashtagDao.addHashtagToPost(postId, hashtagId);
            }
            System.out.println("Post created successfully!");
        } else {
            System.out.println("Post creation failed!");
        }
    }

    public void viewMyPosts(int userId) {

        List<Post> posts = postService.getMyPosts(userId);

        if (posts.isEmpty()) {
            System.out.println("No posts found.");
            return;
        }

        System.out.println("\n--- My Posts ---");
        for (Post post : posts) {
            System.out.println("Post ID: " + post.getPostId());
            System.out.println("Content: " + post.getContent());
            System.out.println("--------------");
        }
    }

//    public void viewFeed() {
//
//        List<Post> posts = postService.getFeed();
//
//        if (posts.isEmpty()) {
//            System.out.println("No posts in feed.");
//            return;
//        }
//
//        System.out.println("\n--- Feed ---");
//        for (Post post : posts) {
//            System.out.println("Post ID: " + post.getPostId());
//            System.out.println("User ID: " + post.getUserId());
//            System.out.println("Content: " + post.getContent());
//            System.out.println("--------------");
//        }
//    }
    public void searchPostsByHashtag() {

        System.out.print("Enter hashtag to search (without #): ");
        String tag = scanner.nextLine();

        List<Post> posts = postService.getPostsByHashtag(tag);

        if (posts.isEmpty()) {
            System.out.println("No posts found for #" + tag);
            return;
        }

        System.out.println("\n--- Posts with #" + tag + " ---");
        for (Post post : posts) {
            System.out.println("Post ID: " + post.getPostId());
            System.out.println("User ID: " + post.getUserId());
            System.out.println("Content: " + post.getContent());
            System.out.println("--------------");
        }
    }
    public void viewPersonalizedFeed(int userId) {

        List<Post> posts = postService.getPersonalizedFeed(userId);

        if (posts.isEmpty()) {
            System.out.println("No posts from connections or followed users.");
            return;
        }

        System.out.println("\n--- Your Feed ---");
        for (Post post : posts) {
            System.out.println("Post ID: " + post.getPostId());
            System.out.println("User ID: " + post.getUserId());
            System.out.println("Content: " + post.getContent());
            System.out.println("--------------");
        }
    }



    public void editPost() {

        System.out.print("Enter post ID to edit: ");
        int postId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter new content: ");
        String content = scanner.nextLine();

        if (postService.updatePost(postId, content)) {
            System.out.println("Post updated successfully!");
        } else {
            System.out.println("Post update failed!");
        }
    }
    public void repost(int userId) {

        System.out.print("Enter post ID to repost: ");
        int postId = scanner.nextInt();
        scanner.nextLine();

        if (postService.repost(postId, userId)) {
            System.out.println("Post reposted successfully!");
        } else {
            System.out.println("Repost failed.");
        }
    }


    public void deletePost() {

        System.out.print("Enter post ID to delete: ");
        int postId = scanner.nextInt();
        scanner.nextLine();

        if (postService.deletePost(postId)) {
            System.out.println("Post deleted successfully!");
        } else {
            System.out.println("Post deletion failed!");
        }
    }
    public void viewPostAnalytics() {

        System.out.print("Enter post ID: ");
        int postId = scanner.nextInt();
        scanner.nextLine();

        postService.viewPostAnalytics(postId);
    }

}
