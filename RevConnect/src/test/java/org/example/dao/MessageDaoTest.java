package org.example.dao;

import org.example.models.Message;
import org.example.models.User;
import org.example.models.UserRole;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class MessageDaoTest {

    private MessageDao messageDao;
    private UserDao userDao;

    private int senderId;
    private int receiverId;

    @BeforeEach
    void setUp() {

        messageDao = new MessageDao();
        userDao = new UserDao();

        // ---------- create sender ----------
        User sender = new User();
        sender.setEmail("sender_test@gmail.com");
        sender.setUsername("sender_test");
        sender.setPassword("$2a$12$dummyhash");
        sender.setRole(UserRole.PERSONAL);
        userDao.register(sender);
        senderId = userDao.getUserIdByUsername("sender_test");

        // ---------- create receiver ----------
        User receiver = new User();
        receiver.setEmail("receiver_test@gmail.com");
        receiver.setUsername("receiver_test");
        receiver.setPassword("$2a$12$dummyhash");
        receiver.setRole(UserRole.PERSONAL);
        userDao.register(receiver);
        receiverId = userDao.getUserIdByUsername("receiver_test");
    }

    @Test
    void testSendMessage() {

        Message msg = new Message();
        msg.setSenderId(senderId);
        msg.setReceiverId(receiverId);
        msg.setMessageText("Hello test!");

        boolean result = messageDao.sendMessage(msg);

        assertTrue(result);
    }

    @Test
    void testGetInbox() {

        // send a message first
        Message msg = new Message();
        msg.setSenderId(senderId);
        msg.setReceiverId(receiverId);
        msg.setMessageText("Inbox test");
        messageDao.sendMessage(msg);

        List<Message> inbox = messageDao.getInbox(receiverId);

        assertFalse(inbox.isEmpty());
    }

    @Test
    void testUpdateReadStatus() {

        Message msg = new Message();
        msg.setSenderId(senderId);
        msg.setReceiverId(receiverId);
        msg.setMessageText("Read status test");
        messageDao.sendMessage(msg);

        List<Message> inbox = messageDao.getInbox(receiverId);
        int messageId = inbox.get(0).getMessageId();

        boolean updated = messageDao.updateReadStatus(messageId, true);

        assertTrue(updated);
    }

    @Test
    void testChatHistory() {

        Message msg = new Message();
        msg.setSenderId(senderId);
        msg.setReceiverId(receiverId);
        msg.setMessageText("Chat history test");
        messageDao.sendMessage(msg);

        List<Message> history =
                messageDao.getChatHistory(senderId, receiverId);

        assertFalse(history.isEmpty());
    }
}
