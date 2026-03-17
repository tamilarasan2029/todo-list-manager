package com.project.todo.service;

import com.project.todo.model.Task;
import java.util.ArrayList;
import java.util.List;

public class TaskService {

    private List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void showTasks() {
        for (Task task : tasks) {
            System.out.println(task.getId() + " - " + task.getTitle() +
                    " - Completed: " + task.isCompleted());
        }
    }

    public void completeTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.markCompleted();
            }
        }
    }
}