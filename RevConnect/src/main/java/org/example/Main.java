package org.example;

import org.example.controller.*;
import org.example.models.User;
import org.example.models.UserRole;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Controllers
        AuthController authController = new AuthController();
        ProfileController profileController = new ProfileController();
        UserController userController = new UserController();
        PostController postController = new PostController();
        LikeController likeController = new LikeController();
        CommentController commentController = new CommentController();
        ConnectionController connectionController = new ConnectionController();
        FollowController followController = new FollowController();
        NotificationController notificationController = new NotificationController();
        NotificationPreferenceController notificationPreferenceController =
                new NotificationPreferenceController();
        BusinessController businessController = new BusinessController();
        MessageController messageController = new MessageController();
        PasswordController passwordController = new PasswordController();


        boolean exit = false;

        while (!exit) {

            System.out.println("\n===== RevConnect =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Forgot Password");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> authController.register();

                case 2 -> {
                    User user = authController.login();
                    if (user != null) {
                        showUserMenu(
                                scanner,
                                user,
                                profileController,
                                userController,
                                postController,
                                likeController,
                                commentController,
                                connectionController,
                                followController,
                                notificationController,
                                notificationPreferenceController,
                                businessController,
                                messageController,
                                passwordController

                        );
                    }
                }

                case 3 -> passwordController.forgotPassword(); // HERE

                case 4 -> {
                    exit = true;
                    System.out.println("Thank you for using RevConnect!");
                }

                default -> System.out.println("Invalid choice!");
            }
        }
        scanner.close();
    }

    // =====================================================
    // USER DASHBOARD
    // =====================================================
    private static void showUserMenu(
            Scanner scanner,
            User user,
            ProfileController profileController,
            UserController userController,
            PostController postController,
            LikeController likeController,
            CommentController commentController,
            ConnectionController connectionController,
            FollowController followController,
            NotificationController notificationController,
            NotificationPreferenceController notificationPreferenceController,
            BusinessController businessController,
            MessageController messageController,
            PasswordController passwordController) {

        boolean logout = false;

        while (!logout) {

            System.out.println("\n=== User Dashboard ===");
            System.out.println("1. Profile Management");
            System.out.println("2. Post Management");
            System.out.println("3. Engagement (Like & Comment)");
            System.out.println("4. Connections & Follow");
            System.out.println("5. Notifications");
            System.out.println("6. Business Features");
            System.out.println("7. Messaging");
            System.out.println("8. Change Password");
            System.out.println("9. Logout");


            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> profileMenu(scanner, user, profileController, userController);
                case 2 -> postMenu(scanner, user, postController);
                case 3 -> engagementMenu(scanner, user, likeController, commentController);
                case 4 -> networkMenu(scanner, user, connectionController, followController);
                case 5 -> notificationMenu(scanner, user,
                        notificationController, notificationPreferenceController);
                case 6 -> {
                    if (user.getRole() == UserRole.BUSINESS) {
                        businessMenu(scanner, user, businessController,postController);
                    } else {
                        System.out.println("Business features are for BUSINESS accounts only.");
                    }
                }
                case 7 -> messageMenu(scanner, user, messageController);
                case 8 -> passwordController.changePassword(user.getId());
                case 9 -> logout = true;

                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // =====================================================
    // PROFILE MENU
    // =====================================================
    private static void profileMenu(
            Scanner scanner,
            User user,
            ProfileController profileController,
            UserController userController
    ) {

        boolean back = false;

        while (!back) {
            System.out.println("\n--- Profile Menu ---");
            System.out.println("1. Create Profile");
            System.out.println("2. View My Profile");
            System.out.println("3. Edit My Profile");
            System.out.println("4. Search Users");
            System.out.println("5. Back");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> profileController.createProfile(user.getId());
                case 2 -> profileController.viewProfile(user.getId());
                case 3 -> profileController.editProfile(user.getId());
                case 4 -> userController.searchUsers();
                case 5 -> back = true;
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // =====================================================
    // POST MENU
    // =====================================================
    private static void postMenu(
            Scanner scanner,
            User user,
            PostController postController
    ) {

        boolean back = false;

        while (!back) {
            System.out.println("\n--- Post Menu ---");
            System.out.println("1. Create Post");
            System.out.println("2. View My Posts");
            System.out.println("3. View Feed");
            System.out.println("4. Edit Post");
            System.out.println("5. Delete Post");
            System.out.println("6. Repost / Share Post");
            System.out.println("7. Search Posts by Hashtag");
            System.out.println("8. View Post Analytics");
            System.out.println("9. Back");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> postController.createPost(user.getId());
                case 2 -> postController.viewMyPosts(user.getId());
                case 3 -> postController.viewPersonalizedFeed(user.getId());
                case 4 -> postController.editPost();
                case 5 -> postController.deletePost();
                case 6 -> postController.repost(user.getId());
                case 7 -> postController.searchPostsByHashtag();
                case 8 -> postController.viewPostAnalytics();
                case 9 -> back = true;
                default -> System.out.println("Invalid choice!");
            }
        }
    }
    // =====================================================
// BUSINESS MENU (ONLY FOR BUSINESS ROLE)
// =====================================================
    private static void businessMenu(
            Scanner scanner,
            User user,
            BusinessController businessController,
            PostController postController
    ) {

        // Optional role check (recommended)
        if (!user.getRole().name().equals("BUSINESS")) {
            System.out.println("Access denied. Business account required.");
            return;
        }

        boolean back = false;

        while (!back) {

            System.out.println("\n--- Business Menu ---");
            System.out.println("1. Create Business Profile");
            System.out.println("2. Add External Link");
            System.out.println("3. View External Links");
            System.out.println("4. Create Promotional Post");
            System.out.println("5. Back");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> businessController.createBusinessProfile(user.getId());
                case 2 -> businessController.addExternalLink(user.getId());
                case 3 -> businessController.viewExternalLinks(user.getId());
                case 4 -> postController.createPost(user.getId()); // reuse
                case 5 -> back = true;
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // =====================================================
    // ENGAGEMENT MENU
    // =====================================================
    private static void engagementMenu(
            Scanner scanner,
            User user,
            LikeController likeController,
            CommentController commentController
    ) {

        boolean back = false;

        while (!back) {
            System.out.println("\n--- Engagement Menu ---");
            System.out.println("1. Like Post");
            System.out.println("2. Unlike Post");
            System.out.println("3. Add Comment");
            System.out.println("4. View Comments");
            System.out.println("5. Delete My Comment");
            System.out.println("6. Back");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> likeController.likePost(user.getId());
                case 2 -> likeController.unlikePost(user.getId());
                case 3 -> commentController.addComment(user.getId());
                case 4 -> commentController.viewComments();
                case 5 -> commentController.deleteMyComment(user.getId());
                case 6 -> back = true;
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // =====================================================
    // NETWORK MENU
    // =====================================================
    private static void networkMenu(
            Scanner scanner,
            User user,
            ConnectionController connectionController,
            FollowController followController
    ) {

        boolean back = false;

        while (!back) {
            System.out.println("\n--- Network Menu ---");
            System.out.println("1. Send Connection Request");
            System.out.println("2. View Pending Requests");
            System.out.println("3. Accept Connection");
            System.out.println("4. Reject Connection");
            System.out.println("5. View My Connections");
            System.out.println("6. Remove Connection");
            System.out.println("7. Follow User");
            System.out.println("8. Unfollow User");
            System.out.println("9. View Followers");
            System.out.println("10. View Following");
            System.out.println("11. Back");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> connectionController.sendRequest(user.getId());
                case 2 -> connectionController.viewPending(user.getId());
                case 3 -> connectionController.acceptReject(true);
                case 4 -> connectionController.acceptReject(false);
                case 5 -> connectionController.viewConnections(user.getId());
                case 6 -> connectionController.removeConnection();
                case 7 -> followController.follow(user.getId(), user.getRole());
                case 8 -> followController.unfollow(user.getId(), user.getRole());
                case 9 -> followController.viewFollowers(user.getId());
                case 10 -> followController.viewFollowing(user.getId());
                case 11 -> back = true;
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // =====================================================
    // NOTIFICATION MENU
    // =====================================================
    private static void notificationMenu(
            Scanner scanner,
            User user,
            NotificationController notificationController,
            NotificationPreferenceController notificationPreferenceController
    ) {

        boolean back = false;

        while (!back) {
            System.out.println("\n--- Notifications Menu ---");
            System.out.println("1. View Unread Notifications");
            System.out.println("2. View All Notifications");
            System.out.println("3. Mark Notification as Read");
            System.out.println("4. Notification Preferences");
            System.out.println("5. Back");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> notificationController.viewUnread(user.getId());
                case 2 -> notificationController.viewAll(user.getId());
                case 3 -> notificationController.markAsRead();
                case 4 -> notificationPreferenceController.managePreferences(user.getId());
                case 5 -> back = true;
                default -> System.out.println("Invalid choice!");
            }
        }
    }
    // =====================================================
// MESSAGE MENU
// =====================================================
    private static void messageMenu(
            Scanner scanner,
            User user,
            MessageController messageController
    ) {

        boolean back = false;

        while (!back) {

            System.out.println("\n--- Messaging Menu ---");
            System.out.println("1. Send Message");
            System.out.println("2. View Inbox");
            System.out.println("3. Mark Message as Read");
            System.out.println("4. Mark Message as Unread");
            System.out.println("5. Delete Message");
            System.out.println("6. View Chat History");
            System.out.println("7. Back");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> messageController.sendMessage(user.getId());
                case 2 -> messageController.viewInbox(user.getId());
                case 3 -> messageController.markReadUnread(true);
                case 4 -> messageController.markReadUnread(false);
                case 5 -> messageController.deleteMessage(user.getId());
                case 6 -> messageController.viewChatHistory(user.getId());
                case 7 -> back = true;
                default -> System.out.println("Invalid choice!");
            }
        }
    }

}
