package org.example.service;

import org.example.dao.LikeDao;
import org.example.dao.PostDao;

public class LikeService {

    private final LikeDao likeDao = new LikeDao();
    private final PostDao postDao = new PostDao();
    private final NotificationService notificationService =
            new NotificationService();

    public boolean likePost(int postId, int userId) {

        boolean success = likeDao.likePost(postId, userId);

        if (success) {
            int postOwnerId = postDao.getPostOwnerId(postId);

            if (postOwnerId != userId) {
                // PASS refId = postId
                notificationService.createNotification(
                        postOwnerId,
                        "LIKE",
                        postId,
                        "User " + userId + " liked your post"
                );
                System.out.println("Notification sent successfully");
            }
        }

        return success;
    }

    public boolean unlikePost(int postId, int userId) {
        return likeDao.unlikePost(postId, userId);
    }
}
