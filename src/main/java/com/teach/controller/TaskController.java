package com.teach.controller;

import com.teach.dto.req.TaskReqDTO;
import com.teach.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody TaskReqDTO data) {
        taskService.create(data);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Task created successfully!");
    }
}