package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class TaskList {
    private ArrayList<Task> uncompletedTasks;
    private ArrayList<Task> completedTasks;
    
    public TaskList() {
        uncompletedTasks = new ArrayList<Task>();
        completedTasks = new ArrayList<Task>();
    }
    
    public void addTask(String taskName) {
        Task newTask = new Task(taskName);
        uncompletedTasks.add(newTask);
    }

    public void addTask(String taskName, boolean taskIsCompleted) {
        Task newTask = new Task(taskName, taskIsCompleted);
        if(taskIsCompleted) {
            completedTasks.add(newTask);    
        }
        else {
            uncompletedTasks.add(newTask);
        }
    }
    
    public void deleteTask(Task task) {
        if(task.getIsCompleted()) {
            completedTasks.remove(task);
        }
        else {
            uncompletedTasks.remove(task);
        }
    }
    
    public void changeTaskName(Task task, String newTaskName) {
        task.setTaskName(newTaskName);
    }
    
    public void changeTaskCompletion(Task task, boolean finished) {
        task.setIsCompleted(finished);
        if(finished) {
            uncompletedTasks.remove(task);
            completedTasks.add(task);

        }
        else {
            uncompletedTasks.add(task);
            completedTasks.remove(task);
        }
    }
    
    public ArrayList<Task> getUncompletedTasks() {
        return uncompletedTasks;
    }

    public ArrayList<Task> getCompletedTasks() {
        return completedTasks;
    }
    
    public void save() {
        
        // https://www.w3schools.com/java/java_files_write.asp
        // write each line in file, first line for number of tasks
        // alternating lines of task name and completion

        try {
            FileWriter writer = new FileWriter("src/main/resources/tasks.txt");
            writer.write((uncompletedTasks.size() + completedTasks.size()) + "\n");
            for(Task i : uncompletedTasks) {
                writer.write(i.getTaskName() + "\n");
                writer.write(i.getIsCompleted() + "\n");
            }
            for(Task i : completedTasks) {
                writer.write(i.getTaskName() + "\n");
                writer.write(i.getIsCompleted() + "\n");
            }
            writer.close();
        }
        catch(IOException e) {
            System.out.println("Error");
        }
    }
    
    public void load() {
        
        // https://www.w3schools.com/java/java_files_read.asp
        // read in from saved file

        try {
            File taskFile = new File("src/main/resources/tasks.txt");
            Scanner reader = new Scanner(taskFile);
            int numOfTasks = Integer.parseInt(reader.nextLine());
            
            for(int i = 0; i < numOfTasks; i++) {

                String taskName = "";
                boolean taskIsCompleted = false;
                if(reader.hasNextLine()) {
                    taskName = reader.nextLine();
                }
                if(reader.hasNextLine()) {
                    taskIsCompleted = Boolean.parseBoolean(reader.nextLine());
                }
                
                this.addTask(taskName, taskIsCompleted);
            }
            reader.close();   
        }


        catch(FileNotFoundException e) {
            System.out.println("Error");
        }
        
    }
    
}