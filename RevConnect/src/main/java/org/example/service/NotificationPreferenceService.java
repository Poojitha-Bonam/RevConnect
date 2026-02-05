package org.example.service;

import org.example.dao.NotificationPreferenceDao;

public class NotificationPreferenceService {

    private final NotificationPreferenceDao dao =
            new NotificationPreferenceDao();

    public boolean isEnabled(int userId, String type) {
        return dao.isEnabled(userId, type);
    }

    public boolean enable(int userId, String type) {
        return dao.updatePreference(userId, type, true);
    }

    public boolean disable(int userId, String type) {
        return dao.updatePreference(userId, type, false);
    }
}
