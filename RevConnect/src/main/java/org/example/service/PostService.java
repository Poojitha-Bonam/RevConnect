package org.example.service;

import org.example.dao.CommentDao;
import org.example.dao.LikeDao;
import org.example.dao.PostDao;
import org.example.models.Post;

import java.util.List;

public class PostService {

    private PostDao postDao = new PostDao();
    private LikeDao likeDao = new LikeDao();
    private CommentDao commentDao = new CommentDao();

    // ---------------- CREATE POST ----------------
    public boolean createPost(Post post) {
        return postDao.createPost(post);
    }

    public void viewPostAnalytics(int postId) {
        int likes = likeDao.countLikes(postId);
        int comments = commentDao.countComments(postId);

        System.out.println("Likes: " + likes);
        System.out.println("Comments: " + comments);
    }

    // REQUIRED for HASHTAG MODULE
    public int getLastInsertedPostId() {
        return postDao.getLastInsertedPostId();
    }

    public List<Post> getMyPosts(int userId) {
        return postDao.getPostsByUserId(userId);
    }

    public List<Post> getFeed() {
        return postDao.getAllPosts();
    }

    public boolean updatePost(int postId, String content) {
        return postDao.updatePost(postId, content);
    }

    public boolean deletePost(int postId) {
        return postDao.deletePost(postId);
    }
    // ---------------- (OPTIONAL) SEARCH BY HASHTAG ----------------
    public List<Post> getPostsByHashtag(String tag) {
        return postDao.getPostsByHashtag(tag);
    }
    public List<Post> getPersonalizedFeed(int userId) {
        return postDao.getFeedForUser(userId);
    }
    public boolean repost(int originalPostId, int userId) {

        Post original = postDao.getPostById(originalPostId);

        if (original == null) return false;

        Post repost = new Post();
        repost.setUserId(userId);
        repost.setContent("Reposted:\n" + original.getContent());

        return postDao.createPost(repost);
    }

}