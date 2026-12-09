package com.hkp.manager;

import com.hkp.model.DevelopmentTask;
import com.hkp.model.MaintenanceTask;
import com.hkp.model.Task;
import com.hkp.model.TaskStatus;

import java.util.*;

public class TaskManager {

    private Set<String> tag = new HashSet<>();
    private Map<Long, Task> taskHashmap = new HashMap<>();
    private Deque<Task> pendingTask = new ArrayDeque<>();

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
            long id = sc.nextLong();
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
            } else {
                task = new MaintenanceTask(id, title, priority, owner, status);
            }

            storeTask(task);
        }
    }

    public void storeTask(Task task) {
        if (!pendingTask.contains(task)){
            pendingTask.offer(task);
            System.out.println("Task added successfully \n");
        }
        else
            System.out.println("Duplicate Task ID");
    }

    public void processTask(){
        Long id = (pendingTask.poll()).getTaskID();
        if (id == null)
            System.out.println("No Pending Tasks");
        else
            System.out.println("Process → Task "+id);
    }

    public Long peekNextTask(){
        long id = (pendingTask.peek()).getTaskID();
        System.out.println("Peek → Task "+id);
        return id;
    }

    public void addUrgentTask(Task t){
        pendingTask.addFirst(t);
        System.out.println("Urgent task added → "+t.getTaskID());
    }

    public Task findTaskById(long taskId){
        return taskHashmap.get(taskId);
    }

    public void mapSemanticsDemo(long id, Task t1, Task t2) {
        taskHashmap.put(id, t1);
        System.out.println("Key " + id + " Before Replacement ");
        displayTaskDetails(t1);
        taskHashmap.put(id, t2);
        System.out.println("Key " + id + " After Replacement : ");
        displayTaskDetails(t2);
    }

    /**
     *  updateStatus() method is used modify the status.
     */
    public void updateStatus(long taskId, TaskStatus status){
        Task task = findTaskById(taskId);
        if( task != null) {
            if (status == TaskStatus.DONE) {
                task.completeStatus();
                //System.out.println("Complete " + taskId + " - " + status);
            } else if (status == TaskStatus.TODO) {
                task.reopenStatus();
                //System.out.println("Reopened " + taskId + " - " + status);
            } else {
                task.inprogressStatus();
                //System.out.println("In Progress " + taskId + " - " + status);
            }
            System.out.println("Update " + taskId + " -> Successful");
        }
        else
            System.out.println("Update failed, Task Not Found");
    }

    /**
     *
     * displayAllTaskDetails() Displays all the task details which are stored.
     *
     */
    public void displayAllTaskDetails(){
        System.out.println("Tasks: " + taskHashmap.size());
        for(Task t : taskHashmap.values()) {
            System.out.println(t.getTaskID() + " - " + t.getTaskTitle() + " - " + t.getTaskPriority() + " - " + t.getTaskStatus() + " - " + t.getOwner());
        }
    }

    /**
     *
     * displayTaskDetails() Display the task details which are stored.
     *
     */
    public void displayTaskDetails(Task t){
        System.out.println(t.getTaskID() + " - " + t.getTaskTitle() + " - " + t.getTaskPriority() + " - " + t.getTaskStatus() + " - " + t.getOwner());
    }

    public void removeTask(long id) {
        Task t = findTaskById(id);
        if (t != null) {
            taskHashmap.remove(id);
            System.out.println("Remove " + id + " -> Successful");
        }
        else
            System.out.println("Remove " + id + " -> Failed. Task not found.");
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
            System.out.println("Contains " + tagValue + ": " + tagExist);
        return tagExist;
    }

    private void displayTags(){
        System.out.println("HashSet output: " + tag.toString());
    }

    public void addTaskAutomatically() {
        Task t1 = new DevelopmentTask(101, "Learn Java", "high", "Rishi", "IN_PROGRESS");
        Task t2 = new DevelopmentTask(102, "Write Java", "low", "Rishi", "TODO");
        Task t3 = new DevelopmentTask(103, "Teach Java", "low", "Rishi", "TODO");
        storeTask(t1);
        storeTask(t2);
        storeTask(t3);
    }
}
