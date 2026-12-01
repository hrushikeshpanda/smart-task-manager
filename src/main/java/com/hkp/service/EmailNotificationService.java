package com.hkp.service;

/**
 * EmailNotificationService is used to send update about email service
 */
public class EmailNotificationService implements NotificationService {
    /**
     * sendTaskUpdate() print about the update of email service
     */
    @Override
    public void sendTaskUpdate() {
        System.out.println("Task update sent via Email");
    }
}
