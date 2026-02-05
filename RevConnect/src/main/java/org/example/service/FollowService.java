package org.example.service;

import org.example.dao.FollowDao;
import org.example.service.NotificationService;

import java.util.List;

public class FollowService {

    private final FollowDao dao = new FollowDao();
    private final NotificationService notificationService =
            new NotificationService();

    public boolean follow(int followerId, int followingId) {

        boolean success = dao.follow(followerId, followingId);

        if (success) {
            //refId = followerId (who followed) (Create notification)
            notificationService.createNotification(
                    followingId,
                    "FOLLOW",
                    followerId,
                    "User " + followerId + " started following you"
            );
        }

        return success;
    }

    public boolean unfollow(int followerId, int followingId) {
        return dao.unfollow(followerId, followingId);
    }

    public List<Integer> followers(int userId) {
        return dao.getFollowers(userId);
    }

    public List<Integer> following(int userId) {
        return dao.getFollowing(userId);
    }
}
