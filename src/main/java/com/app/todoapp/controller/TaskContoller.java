package com.app.todoapp.controller;

import com.app.todoapp.model.Task;
import com.app.todoapp.services.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller //search for file.. restcontroller for rest api json
//@RequestMapping("/tasks")

public class TaskContoller {

    private final TaskService taskService;

    public TaskContoller(TaskService taskService) {
        this.taskService = taskService;
    }//Constructor injection

    @GetMapping
    public String getTask(Model model){
        List<Task> tasks=taskService.getAllTasks();
        model.addAttribute("tasks",tasks);//data from service collected in tasks & passed in "tasks" and calls "task.html"
        return  "tasks";//templete html file thymeleaf
    }

    @PostMapping
    public String CreateTask(@RequestParam String title){
        taskService.CreateTask(title);//data from service
        return  "redirect:/";//used for reload automatically after adding task
    }

    @GetMapping("/{id}delete")
    public String deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return  "redirect:/";
    }

    @GetMapping("/{id}toggle")
    public String toggleTask(@PathVariable Long id){
        taskService.toggleTask(id);
        return  "redirect:/";
    }
}
