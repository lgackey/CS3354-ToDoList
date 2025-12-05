package org.example;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

/*
sources for Swing GUI
https://www.geeksforgeeks.org/advance-java/java-actionlistener-in-awt/
https://www.geeksforgeeks.org/java/java-swing-jtextfield/
https://www.geeksforgeeks.org/java/java-joptionpane/
https://www.geeksforgeeks.org/java/java-swing-jpanel-with-examples/
*/

public class Main {
    public static void main(String[] args) {
        
        // initialization 
        TaskList taskList = new TaskList();
        JFrame todoFrame = new JFrame("Todo List");
        todoFrame.setSize(600, 500);
        todoFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // stuff for new tasks
        JPanel newTaskPanel = new JPanel(new BorderLayout());
        JTextField taskNameInput = new JTextField("Enter Task Name Here:");
        JButton addTaskButton = new JButton("Create Task");
        JButton saveTasksButton = new JButton("Save Tasks");
        JButton loadTasksButton = new JButton("Load Tasks");
        JPanel tasksButtons = new JPanel(new FlowLayout());

        // add to panel
        newTaskPanel.add(taskNameInput, BorderLayout.NORTH);
        tasksButtons.add(addTaskButton);
        tasksButtons.add(saveTasksButton);
        tasksButtons.add(loadTasksButton);
        newTaskPanel.add(tasksButtons, BorderLayout.SOUTH);
        
        // stuff for uncompleted tasks
        JPanel uncompletedTaskPanel = new JPanel(new BorderLayout());
        JLabel uncompletedLabel = new JLabel("Uncompleted Tasks");
        DefaultListModel<Task> uncompletedTasksModel = new DefaultListModel<Task>();
        JList<Task> uncompletedTaskList = new JList<>(uncompletedTasksModel);
        JScrollPane uncompletedTaskListScroll = new JScrollPane(uncompletedTaskList);
        
        // buttons for existing tasks
        JButton completeButton = new JButton("Complete");
        JButton deleteButton = new JButton("Delete Task");
        JButton editButton = new JButton("Edit");
        
        uncompletedTaskPanel.add(uncompletedLabel);
        uncompletedTaskPanel.add(uncompletedTaskListScroll, BorderLayout.NORTH);
        
        // stuff for completed tasks
        JPanel completedTaskPanel = new JPanel(new BorderLayout());
        JLabel completedLabel = new JLabel("Completed Tasks");
        DefaultListModel<Task> completedTasksModel = new DefaultListModel<Task>();
        JList<Task> completedTaskList = new JList<>(completedTasksModel);
        JScrollPane completedTaskListScroll = new JScrollPane(completedTaskList);
        JButton uncompleteButton = new JButton("Uncomplete");
        
        JPanel bottomButtons = new JPanel(new FlowLayout());

        // add to panel
        completedTaskPanel.add(completedLabel);
        completedTaskPanel.add(completedTaskListScroll, BorderLayout.NORTH);
        bottomButtons.add(completeButton);
        bottomButtons.add(uncompleteButton);
        bottomButtons.add(deleteButton);
        bottomButtons.add(editButton);
        completedTaskPanel.add(bottomButtons, BorderLayout.SOUTH);
        
        // add task event listener
        addTaskButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                taskList.addTask(taskNameInput.getText());
                taskNameInput.setText("");
                
                uncompletedTasksModel.clear();
                
                for(Task i : taskList.getUncompletedTasks()) {
                    uncompletedTasksModel.addElement(i);
                }
            }
        });
        
        // save task event listener
        saveTasksButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                taskList.save();
            }
        });
        
        // load task event listener
        loadTasksButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                taskList.load();
                
                uncompletedTasksModel.clear();
                completedTasksModel.clear();
                
                
                for(Task i : taskList.getCompletedTasks()) {
                    completedTasksModel.addElement(i);
                }
                
                for(Task i : taskList.getUncompletedTasks()) {
                    uncompletedTasksModel.addElement(i);
                }
            }
        });
        
        // un-complete task event listener
        uncompleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Task selected = completedTaskList.getSelectedValue();
                if(selected != null) {
                    taskList.changeTaskCompletion(selected, false);
                    
                    uncompletedTasksModel.clear();
                    completedTasksModel.clear();
                    
                    for(Task i : taskList.getCompletedTasks()) {
                        completedTasksModel.addElement(i);
                    }
                    
                    for(Task i : taskList.getUncompletedTasks()) {
                        uncompletedTasksModel.addElement(i);
                    }
                }
            }
        });
        
        // complete task event listener
        completeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Task selected = uncompletedTaskList.getSelectedValue();
                if(selected != null) {
                    taskList.changeTaskCompletion(selected, true);
                    
                    uncompletedTasksModel.clear();
                    completedTasksModel.clear();
                    
                    for(Task i : taskList.getCompletedTasks()) {
                        completedTasksModel.addElement(i);
                    }
                    
                    for(Task i : taskList.getUncompletedTasks()) {
                        uncompletedTasksModel.addElement(i);
                    }
                }
            }
        });
        
        // delete task event listener
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Task selected = completedTaskList.getSelectedValue();
                if(selected != null) {
                    taskList.deleteTask(selected);
                    
                    uncompletedTasksModel.clear();
                    completedTasksModel.clear();
                    
                    for(Task i : taskList.getCompletedTasks()) {
                        completedTasksModel.addElement(i);
                    }
                    
                    for(Task i : taskList.getUncompletedTasks()) {
                        uncompletedTasksModel.addElement(i);
                    }
                }
                else {
                    selected = uncompletedTaskList.getSelectedValue();
                    if(selected != null) {
                        
                        taskList.deleteTask(selected);
                        
                        uncompletedTasksModel.clear();
                        completedTasksModel.clear();
                        
                        for(Task i : taskList.getCompletedTasks()) {
                            completedTasksModel.addElement(i);
                        }
                        
                        for(Task i : taskList.getUncompletedTasks()) {
                            uncompletedTasksModel.addElement(i);
                        }
                    }
                }
            }
        });

        // edit task event listener
        editButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Task selected = uncompletedTaskList.getSelectedValue();
                if(selected != null) {
                    String newName = JOptionPane.showInputDialog(todoFrame, "Edit Name:", selected.getTaskName());

                    if(newName != "") {
                        taskList.changeTaskName(selected, newName);
                    }



                    uncompletedTasksModel.clear();
                    completedTasksModel.clear();
                    
                    for(Task i : taskList.getCompletedTasks()) {
                        completedTasksModel.addElement(i);
                    }
                    
                    for(Task i : taskList.getUncompletedTasks()) {
                        uncompletedTasksModel.addElement(i);
                    }
                }
            }
        });
        
        // add to frame
        todoFrame.add(newTaskPanel, BorderLayout.NORTH);
        todoFrame.add(uncompletedTaskPanel, BorderLayout.CENTER);
        todoFrame.add(completedTaskPanel, BorderLayout.SOUTH);
        todoFrame.setVisible(true);
    }
}
