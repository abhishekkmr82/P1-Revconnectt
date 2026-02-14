package com.revconnect.service;

import com.revconnect.dao.NotificationDao;

public class NotificationService {

    NotificationDao dao = new NotificationDao();

    public void notifyUser(int userId, String message) throws Exception {
        dao.addNotification(userId, message);
    }

    public void viewNotifications(int userId) throws Exception {
        dao.viewNotifications(userId);
    }

    public void clearNotifications(int userId) throws Exception {
        dao.clearNotifications(userId);
    }
}
