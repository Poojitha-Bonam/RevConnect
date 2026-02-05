package org.example.service;

import org.example.models.Message;
import org.example.models.User;
import org.example.models.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MessageServiceTest {

    private final MessageService messageService = new MessageService();
    private final AuthService authService = new AuthService();

    private int senderId;
    private int receiverId;

    @BeforeEach
    void setupUsers() {

        String unique = String.valueOf(System.currentTimeMillis());

        // Sender
        authService.register(
                "sender_" + unique + "@gmail.com",
                "sender_" + unique,
                "Pass@123",
                UserRole.PERSONAL
        );

        // Receiver
        authService.register(
                "receiver_" + unique + "@gmail.com",
                "receiver_" + unique,
                "Pass@123",
                UserRole.PERSONAL
        );

        senderId =
                authService.login("sender_" + unique, "Pass@123").getId();

        receiverId =
                authService.login("receiver_" + unique, "Pass@123").getId();
    }

    // =====================================
    // SEND MESSAGE
    // =====================================
    @Test
    void testSendMessageSuccess() {

        boolean sent =
                messageService.sendMessage(senderId, receiverId, "Hello!");

        assertTrue(sent);
    }

    // =====================================
    // INBOX
    // =====================================
    @Test
    void testInbox() {

        messageService.sendMessage(senderId, receiverId, "Inbox test");

        List<Message> inbox =
                messageService.inbox(receiverId);

        assertFalse(inbox.isEmpty());
    }

    // =====================================
    // MARK READ / UNREAD
    // =====================================
    @Test
    void testMarkReadUnread() {

        messageService.sendMessage(senderId, receiverId, "Read test");

        Message msg =
                messageService.inbox(receiverId).get(0);

        assertTrue(
                messageService.markReadUnread(msg.getMessageId(), true)
        );

        assertTrue(
                messageService.markReadUnread(msg.getMessageId(), false)
        );
    }

    // =====================================
    // DELETE MESSAGE
    // =====================================
    @Test
    void testDeleteMessage() {

        messageService.sendMessage(senderId, receiverId, "Delete test");

        Message msg =
                messageService.inbox(receiverId).get(0);

        assertTrue(
                messageService.deleteMessage(msg.getMessageId(), receiverId)
        );
    }

    // =====================================
    // BLOCK USER
    // =====================================
    @Test
    void testBlockUser() {

        messageService.blockUser(senderId, receiverId);

        boolean sent =
                messageService.sendMessage(senderId, receiverId, "Blocked");

        assertFalse(sent);
    }
}
