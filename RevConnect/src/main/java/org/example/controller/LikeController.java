package org.example.controller;

import org.example.service.LikeService;
import java.util.Scanner;

public class LikeController {

    private LikeService likeService = new LikeService();
    private Scanner scanner = new Scanner(System.in);

    public void likePost(int userId) {
        System.out.print("Enter post ID to like: ");
        int postId = scanner.nextInt();
        scanner.nextLine();

        if (likeService.likePost(postId, userId))
            System.out.println("Post liked!");
        else
            System.out.println("Already liked this post.");
    }

    public void unlikePost(int userId) {
        System.out.print("Enter post ID to unlike: ");
        int postId = scanner.nextInt();
        scanner.nextLine();

        if (likeService.unlikePost(postId, userId))
            System.out.println("Post unliked!");
        else
            System.out.println("You have not liked this post.");
    }
}
