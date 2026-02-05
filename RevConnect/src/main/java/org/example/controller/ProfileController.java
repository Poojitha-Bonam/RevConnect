package org.example.controller;

import org.example.models.Profile;
import org.example.service.ProfileService;

import java.util.Scanner;

public class ProfileController {

    private Scanner scanner = new Scanner(System.in);
    private ProfileService profileService = new ProfileService();

    public void createProfile(int userId) {

        Profile existing = profileService.getProfile(userId);
        if (existing != null) {
            System.out.println("Profile already exists. Use Edit Profile.");
            return;
        }

        Profile profile = new Profile();
        profile.setUserId(userId);

        System.out.print("Enter name: ");
        profile.setName(scanner.nextLine());

        System.out.print("Enter bio: ");
        profile.setBio(scanner.nextLine());

        System.out.print("Enter location: ");
        profile.setLocation(scanner.nextLine());

        System.out.print("Enter website link: ");
        profile.setWebsiteLink(scanner.nextLine());

        profile.setProfilePicturePath("N/A");

        if (profileService.createProfile(profile)) {
            System.out.println("Profile created successfully!");
        } else {
            System.out.println("Profile creation failed!");
        }
    }

    public void viewProfile(int userId) {

        Profile profile = profileService.getProfile(userId);

        if (profile == null) {
            System.out.println("Profile not found! Please create your profile first.");
            return;
        }

        System.out.println("\n--- Your Profile ---");
        System.out.println("Name     : " + profile.getName());
        System.out.println("Bio      : " + profile.getBio());
        System.out.println("Location : " + profile.getLocation());
        System.out.println("Website  : " + profile.getWebsiteLink());
    }

    public void editProfile(int userId) {

        Profile profile = profileService.getProfile(userId);

        if (profile == null) {
            System.out.println("Profile not found! Please create your profile first.");
            return;
        }

        System.out.print("Enter new bio: ");
        profile.setBio(scanner.nextLine());

        System.out.print("Enter new location: ");
        profile.setLocation(scanner.nextLine());

        if (profileService.updateProfile(profile)) {
            System.out.println("Profile updated successfully!");
        } else {
            System.out.println("Profile update failed!");
        }
    }
}
