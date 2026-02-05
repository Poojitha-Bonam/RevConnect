package org.example.controller;

import org.example.models.BusinessProfile;
import org.example.models.ExternalLink;
import org.example.service.BusinessService;

import java.util.List;
import java.util.Scanner;

public class BusinessController {

    private final BusinessService service = new BusinessService();
    private final Scanner scanner = new Scanner(System.in);

    // =====================================================
    // CREATE BUSINESS PROFILE
    // =====================================================
    public void createBusinessProfile(int userId) {

        // Prevent duplicate business profile
        if (service.getBusinessProfile(userId) != null) {
            System.out.println("Business profile already exists.");
            return;
        }

        BusinessProfile bp = new BusinessProfile();
        bp.setUserId(userId);

        System.out.print("Business Name: ");
        bp.setBusinessName(scanner.nextLine());

        System.out.print("Category: ");
        bp.setCategory(scanner.nextLine());

        System.out.print("Industry: ");
        bp.setIndustry(scanner.nextLine());

        System.out.print("Business Address: ");
        bp.setBusinessAddress(scanner.nextLine());

        System.out.print("Contact Info: ");
        bp.setContactInfo(scanner.nextLine());

        System.out.print("Business Hours: ");
        bp.setBusinessHours(scanner.nextLine());

        boolean created = service.createBusinessProfile(bp);

        if (created) {
            System.out.println("Business profile created successfully!");
        } else {
            System.out.println("Failed to create business profile.");
        }
    }

    // =====================================================
    // ADD EXTERNAL LINK
    // =====================================================
    public void addExternalLink(int userId) {

        BusinessProfile bp = service.getBusinessProfile(userId);

        if (bp == null) {
            System.out.println("Please create a business profile first.");
            return;
        }

        ExternalLink link = new ExternalLink();
        link.setBusinessProfileId(bp.getBusinessProfileId());

        System.out.print("Enter URL: ");
        link.setUrl(scanner.nextLine());

        System.out.print("Enter Description: ");
        link.setDescription(scanner.nextLine());

        boolean added = service.addExternalLink(link);

        if (added) {
            System.out.println("External link added successfully!");
        } else {
            System.out.println("Failed to add external link.");
        }
    }

    // =====================================================
    // VIEW EXTERNAL LINKS
    // =====================================================
    public void viewExternalLinks(int userId) {

        BusinessProfile bp = service.getBusinessProfile(userId);

        if (bp == null) {
            System.out.println("No business profile found.");
            return;
        }

        List<ExternalLink> links =
                service.getExternalLinks(bp.getBusinessProfileId());

        if (links == null || links.isEmpty()) {
            System.out.println("No external links found.");
            return;
        }

        System.out.println("\n--- External Links ---");
        int i = 1;
        for (ExternalLink link : links) {
            System.out.println(
                    i++ + ". " + link.getUrl() +
                            "  |  " + link.getDescription()
            );
        }
    }
}