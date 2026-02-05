package org.example.controller;

import org.example.models.Profile;
import org.example.models.User;
import org.example.service.ProfileService;
import org.example.service.UserService;

import java.util.List;
import java.util.Scanner;

public class UserController {

    private Scanner scanner = new Scanner(System.in);
    private UserService userService = new UserService();
    private ProfileService profileService = new ProfileService();

    // 🔹 Feature 5: Search users
    public void searchUsers() {

        System.out.print("Enter name or username to search: ");
        String keyword = scanner.nextLine();

        List<User> users = userService.searchUsers(keyword);

        if (users.isEmpty()) {
            System.out.println("No users found!");
            return;
        }

        System.out.println("\n--- Search Results ---");
        for (User user : users) {
            System.out.println("ID: " + user.getId() +
                    " | Username: " + user.getUsername());
        }

        System.out.print("\nEnter user ID to view profile: ");
        int userId = scanner.nextInt();
        scanner.nextLine();

        viewOtherUserProfile(userId);
    }

    // 🔹 Feature 4: View other user profile
    public void viewOtherUserProfile(int userId) {

        Profile profile = profileService.getProfileByUserId(userId);

        if (profile == null) {
            System.out.println("Profile not found for this user.");
            return;
        }

        System.out.println("\n--- User Profile ---");
        System.out.println("Name     : " + profile.getName());
        System.out.println("Bio      : " + profile.getBio());
        System.out.println("Location : " + profile.getLocation());
        System.out.println("Website  : " + profile.getWebsiteLink());
    }
}
