/**
 * Copyright (c) 2026 Hrushikesh Panda.
 *
 * All rights are reserved . Reproduction in whole and in part is prohibited
 * without writing consent to the copyright owner.
 *
 */

package com.hkp.model;

/**
 * NotificationService is an interface used to send update about the service
 * */
public interface NotificationService {
    void sendTaskUpdate();
}

/**
 * EmailNotificationService is used to send update about email service
 */
class EmailNotificationService implements NotificationService {
    /**
     * sendTaskUpdate() print about the update of email service
     */
    @Override
    public void sendTaskUpdate() {
        System.out.println("Task update sent via Email");
    }
}

/**
 * EmailNotificationService is used to send update about email service
 */
class SmsNotificationService implements NotificationService{
    /**
     * sendTaskUpdate() print about the update of sms service
     */
    @Override
    public void sendTaskUpdate() {
        System.out.println("Task update sent via SMS");
    }
}
