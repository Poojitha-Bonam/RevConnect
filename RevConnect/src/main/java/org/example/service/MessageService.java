package org.example.service;

import org.example.dao.MessageDao;
import org.example.models.Message;

import java.util.List;
import java.util.Set;
import java.util.HashSet;

public class MessageService {

    private final MessageDao dao = new MessageDao();

    // In-memory blocked users (NO new table)
    private static final Set<String> blocked = new HashSet<>();

    public boolean sendMessage(int senderId, int receiverId, String text) {

        if (blocked.contains(senderId + "-" + receiverId)) {
            return false;
        }

        Message m = new Message();
        m.setSenderId(senderId);
        m.setReceiverId(receiverId);
        m.setMessageText(text);

        return dao.sendMessage(m);
    }

    public List<Message> inbox(int userId) {
        return dao.getInbox(userId);
    }

    public boolean markReadUnread(int messageId, boolean read) {
        return dao.updateReadStatus(messageId, read);
    }

    public boolean deleteMessage(int messageId, int userId) {
        return dao.deleteMessage(messageId, userId);
    }

    public List<Message> chatHistory(int u1, int u2) {
        return dao.getChatHistory(u1, u2);
    }

    // BLOCK USER (LOGICAL)
    public void blockUser(int blocker, int blockedUser) {
        blocked.add(blocker + "-" + blockedUser);
    }
}
