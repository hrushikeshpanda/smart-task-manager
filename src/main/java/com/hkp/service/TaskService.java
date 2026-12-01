/**
 * Copyright (c) 2026 Hrushikesh Panda.
 *
 * All rights are reserved . Reproduction in whole and in part is prohibited
 * without writing consent to the copyright owner.
 *
 */

package com.hkp.service;

import com.hkp.model.Task;

/**
 * Task Service is a class used to set the Notification service, process a task and invoke the service automatically.
 * */

public class TaskService {

    NotificationService service ;

    /**
     * TaskService is used to assign the service
     * @param service object of a NotificationService
     */
    public TaskService(NotificationService service){
        this.service = service;
    }

    /**
     * setNotificationService used to set the service
     * @param service object of a NotificationService
     */
    public void setNotificationService(NotificationService service)
    {
        System.out.println("\nReplacing notification channel...");
        this.service = service;
    }

    /**
     * processTask is used to display, process the task & invoke the notification service automatically
     * @param task object of task consist of task details
     */
    public void processTask(Task task){
        task.completeStatus();
        System.out.println("Task processed successfully");
        this.service.sendTaskUpdate();
    }

}
