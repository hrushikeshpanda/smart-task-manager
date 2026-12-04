package com.hkp.manager;

import com.hkp.model.DevelopmentTask;
import com.hkp.model.MaintenanceTask;
import com.hkp.model.Task;
import com.hkp.model.TaskStatus;

import java.util.*;

public class TaskManager {

    private List<Task> taskArrayList = new ArrayList<>();
    private List<Task> taskLinkedList = new LinkedList<>();
    private Set<String> tag = new HashSet<>();

    Scanner sc = new Scanner(System.in);

    public void addTask(){
        int numOfTasks;
        int tasktype;
        Task task = null;

        while(true) {
            System.out.println("Enter number of tasks : ");
            numOfTasks = sc.nextInt();
            if (numOfTasks > 0) {
                break;
            }
            System.out.println("The given number is Invalid, please give a number more than 0.");
        }

        for (int i=0; i < numOfTasks ; i++) {
            System.out.println("Enter details of task " + (i + 1));
            System.out.println("=========================");

            while (true) {
                System.out.println("Enter 1 for Development or 2 for Maintenance");
                tasktype = sc.nextInt();
                if (tasktype == 1 || tasktype == 2) {
                    break;
                } else {
                    System.out.println("Task type is Invalid, please enter the mentioned task type.");
                }
            }

            System.out.println("Enter task id : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter task title : ");
            String title = sc.nextLine();

            System.out.println("Enter task priority : ");
            String priority = sc.nextLine().toUpperCase();

            System.out.println("Enter Owner Name : ");
            String owner = sc.nextLine();

            System.out.println("Enter task status TODO / IN_PROGRESS / DONE : ");
            String status = sc.nextLine().toUpperCase();

            if (tasktype == 1) {
                task = new DevelopmentTask(id, title, priority, owner, status);
                task.displayTaskAdded();
            } else {
                task = new MaintenanceTask(id, title, priority, owner, status);
                task.displayTaskAdded();
            }

            storeTask(task);
        }
    }

    public void addTaskAL(int id, int tasktype){
        Task task = null;

            if (tasktype == 1) {
                task = new DevelopmentTask(id, "Loop for AL", "LOW", "Risi", "IN_PROGRESS");
                task.displayTaskAdded();
            } else {
                task = new MaintenanceTask(id, "Loop for AL", "LOW", "Risi", "IN_PROGRESS");
                task.displayTaskAdded();
            }

            storeTask(task);
    }

    public void addTaskLL(int id, int tasktype){
        Task task = null;

        if (tasktype == 1) {
            task = new DevelopmentTask(id, "Loop for LL", "LOW", "Rishi", "IN_PROGRESS");
            task.displayTaskAdded();
        } else {
            task = new MaintenanceTask(id, "Loop for LL", "LOW", "Rihsi", "IN_PROGRESS");
            task.displayTaskAdded();
        }

        storeTaskLL(task);
    }

    public void storeTask(Task task) {
        if(validateId(task.getTaskID())) {
            taskArrayList.add(task);
            System.out.println("Task added successfully in Array List \n");
        }
        else
            System.out.println("Task ID is already exist, task not added");
    }

    public void storeTaskLL(Task task) {
        if(validateIdLL(task.getTaskID())) {
            taskLinkedList.add(task);
            System.out.println("Task added successfully in Linked List \n");
        }
        else
            System.out.println("Task ID is already exist, task not added");
    }

    public boolean validateId(int taskId) {
        boolean taskAdd = false;
        Task task = findTaskById(taskId);
        if (task == null) {
            taskAdd = true;
        }
        return taskAdd;
    }

    public boolean validateIdLL(int taskId) {
        boolean taskAdd = false;
        Task task = findTaskByIdLL(taskId);
        if (task == null) {
            taskAdd = true;
        }
        return taskAdd;
    }

    public Task findTaskById(int taskId){
        Task task = null;
        for (Task t : taskArrayList) {
            if (taskId == t.getTaskID()) {
                task = t;
                break;
            }
        }
        return task;
    }

    public Task findTaskByIdLL(int taskId){
        Task task = null;
        for (Task t : taskLinkedList) {
            if (taskId == t.getTaskID()) {
                task = t;
                break;
            }
        }
        return task;
    }

    /**
     *  updateStatus() method is used modify the status.
     */
    public void updateStatus(int taskId, TaskStatus status){
        Task task = findTaskById(taskId);
        if( task != null) {
            if (status == TaskStatus.DONE) {
                task.completeStatus();
                System.out.println("Complete " + taskId + " - " + status);
            } else if (status == TaskStatus.TODO) {
                task.reopenStatus();
                System.out.println("Reopened " + taskId + " - " + status);
            } else {
                task.inprogressStatus();
                System.out.println("In Progress " + taskId + " - " + status);
            }
            System.out.println("Task " + taskId + " updated successfully");
        }
        else
            System.out.println("Task Not Found");
    }

    /**
     *
     * displayTaskDetails() Displays the task details which are stored.
     *
     */
    public void displayTaskDetails(){
        for(Task t : taskArrayList) {
            System.out.println(t.getTaskID() + " - " + t.getTaskTitle() + " - " + t.getTaskPriority() + " - " + t.getTaskStatus() + " - " + t.getOwner());
        }
    }

    public void displayTaskDetailsLL(){
        for(Task t : taskLinkedList) {
            System.out.println(t.getTaskID() + " - " + t.getTaskTitle() + " - " + t.getTaskPriority() + " - " + t.getTaskStatus() + " - " + t.getOwner());
        }
    }

    public void removeTask(int id) {
        Task t = findTaskById(id);
        if (t != null) {
            taskArrayList.remove(t);
        }
    }

    public void removeTaskLL(int id) {
        Task t = findTaskById(id);
        if (t != null) {
            taskLinkedList.remove(t);
        }
    }

    public void storeTag(){
        String[] tagValue = {"JAVA" , "BACKEND", "SPRING", "JAVA"};
        for (String tValue : tagValue) {
            addTags(tValue);
        }
        System.out.println("Unique tags: "+tag.size());
        tagExist("BACKEND", true);
        removeTags("SPRING");
        System.out.println( );
        displayTags();
    }

    public void addTags(String tagValue) {
        if(tagAdd(tagValue))
            System.out.println("Added " + tagValue + " -> true");
        else
            System.out.println("Added " + tagValue + " -> false");
    }

    private boolean tagAdd(String tagValue) {
        boolean tagAvail = tag.add(tagValue);
        return tagAvail;
    }

    private void removeTags(String tagValue){
        if(tag.contains(tagValue)) {
            tag.remove(tagValue);
            System.out.println("Remove " + tagValue + " -> true");
        }
        else
            System.out.println("Remove " + tagValue + " -> false, tag is not available");
    }

    private boolean tagExist(String tagValue, boolean checkTag){
        boolean tagExist = tag.contains(tagValue);
        if (checkTag)
            System.out.println("Contains " + tagValue + ": true");
        return tagExist;
    }

    private void displayTags(){
        System.out.println("TreeSet output: " + tag.toString());
    }
}
