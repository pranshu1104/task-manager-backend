package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TaskController {
    //Constructor runs once when application starts
    public TaskController() {
        tasks.add(new Task(1L, "Learn Sprint Boot", false));
        tasks.add(new Task(2L, "Build backend project", false));
    }
//In-memory list to store tasks (temporary, replaces DB for  now)
    private List<Task>tasks= new ArrayList<>();

    @GetMapping("/tasks")
    public List<Task> getAllTasks(){
            return tasks;
    }
    @PostMapping("/tasks")
    public Task createTask(@RequestBody Task task){
        if(task.getTitle()==null||task.getTitle().trim().isEmpty())

    {
        throw new RuntimeException("Task title cannot be empty");
    }
        task.setId((long)(tasks.size()+1));
        tasks.add(task);
        return task;
    }
}
