package org.example.controller;

import org.example.models.Comment;
import org.example.service.CommentService;

import java.util.List;
import java.util.Scanner;

public class CommentController {

    private CommentService commentService = new CommentService();
    private Scanner scanner = new Scanner(System.in);

    public void addComment(int userId) {
        System.out.print("Enter post ID: ");
        int postId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter comment: ");
        String text = scanner.nextLine();

        Comment c = new Comment();
        c.setPostId(postId);
        c.setUserId(userId);
        c.setContent(text);

        if (commentService.addComment(c))
            System.out.println("Comment added!");
        else
            System.out.println("Failed to add comment.");
    }

    public void viewComments() {
        System.out.print("Enter post ID: ");
        int postId = scanner.nextInt();
        scanner.nextLine();

        List<Comment> comments = commentService.getComments(postId);

        if (comments.isEmpty()) {
            System.out.println("No comments yet.");
            return;
        }

        System.out.println("\n--- Comments ---");
        for (Comment c : comments) {
            System.out.println("User ID: " + c.getUserId());
            System.out.println("Comment: " + c.getContent());
            System.out.println("--------------");
        }
    }
    public void deleteMyComment(int userId) {

        System.out.print("Enter comment ID to delete: ");
        int commentId = scanner.nextInt();
        scanner.nextLine();

        if (commentService.deleteComment(commentId, userId)) {
            System.out.println("Comment deleted successfully.");
        } else {
            System.out.println("You can delete only your own comments.");
        }
    }

}