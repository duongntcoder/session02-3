package com.example.product_management.controller;

import com.example.product_management.model.Task;
import com.example.product_management.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/tasks")
    public ResponseEntity<List<Task>> findAllTasks(
            @RequestParam(required = false) String search) {

        List<Task> tasks = taskService.findAllTasks();

        if (search != null && !search.isBlank()) {

            tasks = tasks.stream()
                    .filter(task ->
                            task.getTitle()
                                    .toLowerCase()
                                    .contains(search.toLowerCase()))
                    .toList();

        }

        return ResponseEntity.ok(tasks);
    }

}