package org.example.service;

import org.example.dao.CommentDao;
import org.example.dao.PostDao;
import org.example.models.Comment;

import java.util.List;

public class CommentService {

    private final CommentDao commentDao = new CommentDao();
    private final PostDao postDao = new PostDao();

    // 🔔 Notification service
    private final NotificationService notificationService =
            new NotificationService();

    // =====================================================
    // ADD COMMENT + NOTIFICATION
    // =====================================================
    public boolean addComment(Comment comment) {

        boolean added = commentDao.addComment(comment);

        if (added) {
            // get post owner
            int postOwnerId = postDao.getPostOwnerId(comment.getPostId());

            // don't notify if user comments on own post
            if (postOwnerId != comment.getUserId()) {
                notificationService.createNotification(
                        postOwnerId,
                        "COMMENT",
                        comment.getPostId(),
                        "User " + comment.getUserId() + " commented on your post"
                );
            }
        }
        return added;
    }

    // =====================================================
    // VIEW COMMENTS
    // =====================================================
    public List<Comment> getComments(int postId) {
        return commentDao.getCommentsByPostId(postId);
    }

    // =====================================================
    // DELETE OWN COMMENT
    // =====================================================
    public boolean deleteComment(int commentId, int userId) {
        return commentDao.deleteComment(commentId, userId);
    }
}
