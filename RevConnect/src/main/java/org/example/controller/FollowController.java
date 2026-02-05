package org.example.controller;

import org.example.service.FollowService;
import org.example.models.UserRole;
import java.util.Scanner;

public class FollowController {

    private FollowService service = new FollowService();
    private Scanner scanner = new Scanner(System.in);

    public void follow(int userId, UserRole role) {
        if (role == UserRole.BUSINESS) {
            System.out.println("Business accounts cannot follow users.");
            return;
        }
        System.out.print("Enter user ID to follow: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        boolean success = service.follow(userId, id);
        if (success) {
            System.out.println("Successfully followed the user.");
        } else {
            System.out.println("You are already following this user.");
        }

    }

    public void unfollow(int userId, UserRole role) {
        if (role == UserRole.BUSINESS) {
            System.out.println("Business accounts cannot unfollow users.");
            return;
        }
        System.out.print("Enter user ID to unfollow: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        boolean success = service.unfollow(userId, id);
        if (success) {
            System.out.println("Successfully unfollowed the user.");
        } else {
            System.out.println("You are not following this user.");
        }
    }

    public void viewFollowers(int userId) {
        System.out.println("Followers: " + service.followers(userId));
    }

    public void viewFollowing(int userId) {
        System.out.println("Following: " + service.following(userId));
    }
}