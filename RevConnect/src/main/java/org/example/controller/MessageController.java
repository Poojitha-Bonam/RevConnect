package org.example.controller;

import org.example.models.Message;
import org.example.service.MessageService;

import java.util.List;
import java.util.Scanner;

public class MessageController {

    private final MessageService messageService = new MessageService();
    private final Scanner scanner = new Scanner(System.in);

    // ================================
    // SEND MESSAGE
    // ================================
    public void sendMessage(int senderId) {

        System.out.print("Enter receiver user ID: ");
        int receiverId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter message: ");
        String text = scanner.nextLine();

        if (messageService.sendMessage(senderId, receiverId, text)) {
            System.out.println("Message sent successfully!");
        } else {
            System.out.println("Message blocked or failed.");
        }
    }

    // ================================
    // VIEW INBOX
    // ================================
    public void viewInbox(int userId) {

        List<Message> list = messageService.inbox(userId);

        if (list.isEmpty()) {
            System.out.println("Inbox is empty.");
            return;
        }

        System.out.println("\n--- Inbox ---");
        for (Message m : list) {
            System.out.println("Message ID : " + m.getMessageId());
            System.out.println("From User  : " + m.getSenderId());
            System.out.println("Message   : " + m.getMessageText());
            System.out.println("Read      : " + (m.isRead() ? "Yes" : "No"));
            System.out.println("---------------------");
        }
    }

    // ================================
    // MARK READ / UNREAD  ✅ FIX
    // ================================
    public void markReadUnread(boolean read) {

        System.out.print("Enter message ID: ");
        int messageId = scanner.nextInt();
        scanner.nextLine();

        boolean result = messageService.markReadUnread(messageId, read);

        if (result) {
            System.out.println("Message status updated.");
        } else {
            System.out.println("Invalid message ID.");
        }
    }

    // ================================
    // DELETE MESSAGE
    // ================================
    public void deleteMessage(int userId) {

        System.out.print("Enter message ID to delete: ");
        int messageId = scanner.nextInt();
        scanner.nextLine();

        if (messageService.deleteMessage(messageId, userId)) {
            System.out.println("Message deleted.");
        } else {
            System.out.println("You can delete only your own messages.");
        }
    }

    // ================================
    // CHAT HISTORY
    // ================================
    public void viewChatHistory(int userId) {

        System.out.print("Enter other user ID: ");
        int otherUserId = scanner.nextInt();
        scanner.nextLine();

        List<Message> chat =
                messageService.chatHistory(userId, otherUserId);

        if (chat.isEmpty()) {
            System.out.println("No messages found.");
            return;
        }

        System.out.println("\n--- Chat History ---");
        for (Message m : chat) {
            System.out.println(
                    (m.getSenderId() == userId ? "You: " : "User " + m.getSenderId() + ": ")
                            + m.getMessageText()
            );
        }
    }
}
