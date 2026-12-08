/**
 * Copyright (c) 2026 Hrushikesh Panda.
 * All rights are reserved . Reproduction in whole and in part is prohibited
 * without writing consent to the copyright owner.
 *
 */

package com.hkp.model;

/**
 * Development Task : Calculates the efforts given by user based on condition and print it.
 */
public class DevelopmentTask extends Task{

    /**
     * Create a Development task by using the Task Constructor.
     * @param taskID  unique id to represent the task
     * @param taskTitle name of the task
     * @param taskPriority priority of the task
     * @param status object of TaskStatus enum
     * @param user object of User class
     */
    public DevelopmentTask(long taskID, String taskTitle, String taskPriority, String user, String status) {
        super(taskID, taskTitle, taskPriority,status,user);
    }

    /**
     * displayTaskAdded() is used to inform user that Development Task is added in list.
     */
    @Override
    public void displayTaskAdded(){
        System.out.println("New Development Task is added");
    }
}
