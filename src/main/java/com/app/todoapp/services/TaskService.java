package com.app.todoapp.services;

import com.app.todoapp.model.Task;
import com.app.todoapp.repository.TaskRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepo repo;

    public TaskService(TaskRepo repo) {this.repo = repo;}//Constructor injection

    public List<Task> getAllTasks() {
        return repo.findAll();
    }

    public void CreateTask(String title) {
        Task task=new Task();
        task.setTitle(title);
        task.setCompleted(false);
        repo.save(task);
    }

    public void deleteTask(Long id) {
        repo.deleteById(id);
    }

    public void toggleTask(Long id) {
        Task task= repo.findById(id)
                .orElseThrow(()->new IllegalArgumentException("Invalid task id"));
        task.setCompleted(!task.isCompleted());
        repo.save(task);
    }
}
