package com.hkp.service;

/**
 * SmsNotificationService is used to send update about sms service
 */
public class SmsNotificationService implements NotificationService{
    /**
     * sendTaskUpdate() print about the update of sms service
     */
    @Override
    public void sendTaskUpdate() {
        System.out.println("Task update sent via SMS");
    }
}

