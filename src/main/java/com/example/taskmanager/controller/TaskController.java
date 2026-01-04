package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TaskController {

    @GetMapping("/tasks")
    public List<Task> getAllTasks(){
            List<Task>tasks= new ArrayList<>();
            tasks.add(new Task(1L,"Learn Spring Boot",false));
            tasks.add(new Task(2L,"Build backend project",false));
            tasks.add(new Task(3L,"Escape toxic household",true));
            return tasks;
    }
}
