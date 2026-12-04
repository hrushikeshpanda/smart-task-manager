/**
 * Copyright (c) 2026 Hrushikesh Panda.
 * All rights are reserved . Reproduction in whole and in part is prohibited
 * without writing consent to the copyright owner.
 *
 */

package com.hkp.model;

import com.hkp.manager.TaskManager;

import java.util.Scanner;

/**
 *  Task Management System : Create, Validates, Display a Task with user specific inputs
 */
public class Task {

    private int taskID;
    private String taskTitle;
    private String taskPriority;
    private TaskStatus taskStatus;
    private User user;
    static TaskManager taskManager = new TaskManager();

    /**
     *
     * Creates a TASK with the required details
     *
     * @param taskID  unique id to represent the task
     * @param taskTitle  name of the task
     * @param taskPriority priority of the task
     * @param taskStatus object of TaskStatus enum
     * @param user object of User class
     *
     */
    public Task(int taskID, String taskTitle, String taskPriority, String taskStatus, String user) {
        if(taskDetailsValidation(taskID, taskTitle, taskPriority, taskStatus)) {
            this.taskID = taskID;
            this.taskTitle = taskTitle;
            this.taskPriority = taskPriority;
            this.setTaskStatus(taskStatus);
            this.user = new User(taskID, user);
        }else
            throw new IllegalArgumentException("Invalid Task Details");
    }

    /**
     * Creates for learning overloading
     */
    public Task(){
        this.taskID = 1;
        this.taskTitle = "Default Task";
        this.taskPriority = "LOW";
        this.taskStatus = TaskStatus.TODO;
        this.user = new User(this.taskID, "User");
    }

    /**
        Main Method
     */
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        System.out.println("===================================");
        System.out.println("   Welcome to Smart Task Manager   ");
        System.out.println("===================================");

        while(true){
        System.out.println("\n Menu : ");
        System.out.println("1. Add a Task");
        System.out.println("2. Search a Task");
        System.out.println("3. Update the task status");
        System.out.println("4. Display all tasks");
        System.out.println("5. Remove a Task");
        System.out.println("6. Exit from Application");
        System.out.println("7. Check all operations with AL");
        System.out.println("8. Check all operations with LL");
        System.out.println("9. CRUD tags");
        System.out.println("Enter any number");

        int choice = sc.nextInt();

        switch (choice) {
            case 1 :
                taskManager.addTask();
                break;

            case 2 :
                System.out.println("Enter task id to search : ");
                int tid = sc.nextInt();
                Task t = taskManager.findTaskById(tid);
                if (t == null) {
                    System.out.println("Search " + tid + " - " + "Task Not Found");
                } else {
                    System.out.println("Search " + t.getTaskID() + " - " + t.getTaskTitle());
                }
                break;

            case 3 :
                System.out.println("Enter task id : ");
                int id = sc.nextInt();
                System.out.println("Enter task status to update TODO / IN_PROGRESS / DONE : ");
                String st =sc.next().toUpperCase();
                TaskStatus status = TaskStatus.valueOf(st);
                taskManager.updateStatus(id, status);
                break;

            case 4 :
                taskManager.displayTaskDetails();
                break;

            case 5 :
                System.out.println("Enter task id : ");
                int tId = sc.nextInt();
                taskManager.removeTask(tId);
                break;

            case 6:
                System.exit(0);

            case 7:
                automatiomForAL();
                break;

            case 8:
                automaationForLL();
                break;

            case 9:
                taskManager.storeTag();
                break;

            default :
                throw new IllegalArgumentException("Invalid Choice, Enter proper choice");
        }

        }

    }

    private static void automaationForLL() {
        long startTime =System.currentTimeMillis();
        for(int i= 1 ; i <= 5000 ; i++){
            if ((i%2) == 0){
                taskManager.addTaskLL(i, 1);
            }
            else {
                taskManager.addTaskLL(i, 2);
            }
        }
        for(int i = 3 ; i <= 5000 ; i++){
            if((i%3) == 0)
                taskManager.findTaskByIdLL(i);
        }
        for (int i = 5 ; i <= 5000 ; i++){
            if((i%5) == 0)
                taskManager.removeTaskLL(i);
        }
        long endTime =  System.currentTimeMillis();

        System.out.println("Time took to check with 5000 objects in AL : " + (endTime-startTime));

    }

    private static void automatiomForAL() {
        long startTime =System.currentTimeMillis();
        for(int i= 1 ; i <= 5000 ; i++){
            if ((i%2) == 0){
                taskManager.addTaskAL(i, 1);
            }
            else {
                taskManager.addTaskAL(i, 2);
            }
        }
        for(int i = 3 ; i <= 5000 ; i++){
            if((i%3) == 0)
                taskManager.findTaskById(i);
        }
        for (int i = 5 ; i <= 5000 ; i++){
            if((i%5) == 0)
                taskManager.removeTask(i);
        }
        long endTime =  System.currentTimeMillis();

        System.out.println("Time took to check with 5000 objects in AL : " + (endTime-startTime));
    }

    /**
     *
     * Validates the tasks details which was given by user
     *
     * @param id       task id given by user
     * @param title    task title name given by user
     * @param priority task priority given by user
     * @param status   task status given by user
     * @return true if all inputs are valid, otherwise return false
     *
     */
    public static boolean taskDetailsValidation(int id, String title, String priority, String status) {
        if (id <= 0){
            System.out.println("Id validation is failed, because it needs to be greater than 0 for Task " + id);
            return false;
        }
        else if(title == null || title.trim().isEmpty()) {
            System.out.println("Title validation is failed, because it is empty for Task " + id + " title " + title);
            return false;
        }
        else if(!(priority.equalsIgnoreCase("LOW") || priority.equalsIgnoreCase("MEDIUM") ||
                priority.equalsIgnoreCase("HIGH"))) {
            System.out.println("Priority validation is failed because it does not contains LOW , MEDIUM or HIGH" +
                    " Task " + id + " priority " + priority);
            return false;
        } else if (!(status.equalsIgnoreCase("TODO") || status.equalsIgnoreCase("IN_PROGRESS") || status.equalsIgnoreCase("DONE"))) {
            System.out.println("Status validation is failed because it does not contains mentioned value for" +
                    " Task " + id + " staus " + status);
            return false;
        }

        return true;

    }

    /**
     *
     * returns the taskId which is given by user
     *
     * @return taskId
     */
    public int getTaskID() {
        return this.taskID;
    }

    /**
     *
     * returns the task name which is given by user
     *
     * @return taskTitle
     */
    public String getTaskTitle() {
        return this.taskTitle;
    }

    /**
     * returns the task priority which is given by user
     *
     * @return taskPriority
     */
    public String getTaskPriority() {
        return this.taskPriority;
    }

    /**
     * @param taskStatus this is used to set the status of the Task
     */
    public void setTaskStatus(String taskStatus) {
        if (taskStatus.equalsIgnoreCase(String.valueOf(TaskStatus.DONE))) {
            this.completeStatus();
        } else if (taskStatus.equalsIgnoreCase(String.valueOf(TaskStatus.TODO))) {
            this.reopenStatus();
        } else if (taskStatus.equalsIgnoreCase(String.valueOf(TaskStatus.IN_PROGRESS))) {
            this.inprogressStatus();
        }
    }

    /**
     * returns the task priority which is given by user
     *
     * @return taskStatus
     */
    public TaskStatus getTaskStatus() {
        return this.taskStatus;
    }

    /**
     * returns the task priority which is given by user
     *
     * @return userName
     */
    public String getOwner() {
        return user.getUserName();
    }

    /**
     * completeStatus() method is used to mark the task status as DONE
     */
    public void completeStatus(){
        this.taskStatus = TaskStatus.DONE;
    }

    /**
     * reopenStatus() method is used to mark the task status as TODO
     */
    public void reopenStatus(){
        this.taskStatus = TaskStatus.TODO;
    }

    /**
     * inprogressStatus() method is used to mark the task status as IN_PROGRESS
     */
    public void inprogressStatus(){
        this.taskStatus = TaskStatus.IN_PROGRESS;
    }

    /**
     * displayTaskAdded() is used to inform user that Development Task is added in list.
     */
    public void displayTaskAdded(){
        //Do Nothing
    }
}
