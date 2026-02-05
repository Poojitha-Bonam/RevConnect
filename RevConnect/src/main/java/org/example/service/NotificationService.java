package org.example.service;

import org.example.dao.NotificationDao;
import org.example.models.Notification;

import java.util.List;

public class NotificationService {

    private final NotificationDao dao = new NotificationDao();
    private final NotificationPreferenceService prefService =
            new NotificationPreferenceService();

    public void createNotification(int userId,
                                   String type,
                                   int refId,
                                   String message) {
        System.out.println("DEBUG 1: createNotification CALLED");

        if (!prefService.isEnabled(userId, type)){
            System.out.println("DEBUG 2: Preference DISABLED for " + type);
            return;
        }

        System.out.println("DEBUG 3: Preference ENABLED");
        Notification n = new Notification();
        n.setUserId(userId);
        n.setType(type);
        n.setReferenceId(refId);
        n.setMessage(message);

        dao.create(n);
        System.out.println("DEBUG 4: dao.create() CALLED");
    }

    public List<Notification> unread(int userId) {
        return dao.getUnread(userId);
    }

    public List<Notification> all(int userId) {
        return dao.getAll(userId);
    }

    public void markRead(int notificationId) {
        dao.markAsRead(notificationId);
    }
}
