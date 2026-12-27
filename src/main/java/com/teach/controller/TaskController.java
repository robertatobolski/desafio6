package com.teach.controller;

import com.teach.domain.TaskStatus;
import com.teach.dto.req.TaskPatchReqDTO;
import com.teach.dto.req.TaskReqDTO;
import com.teach.dto.res.TaskResDTO;
import com.teach.service.TaskService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@SecurityRequirement(name = "bearerAuth")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<String> create(@Valid @RequestBody TaskReqDTO data) {
        taskService.create(data);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Task created successfully!");
    }

    @GetMapping
    public ResponseEntity<List<TaskResDTO>> findAll(
            @RequestParam(required = false) TaskStatus status) {
        List<TaskResDTO> tasks;

        if (status == null) {
            tasks = taskService.findAll();
        } else {
            tasks = taskService.findByStatus(status);
        }

        return ResponseEntity.ok(tasks);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<String> update(
            @PathVariable Long id,
            @RequestBody TaskPatchReqDTO data
    ) {
        taskService.update(id, data);
        return ResponseEntity.ok("Task updated successfully!");
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResDTO> findById(@PathVariable Long id) {
        TaskResDTO task = taskService.findById(id);
        return ResponseEntity.ok(task);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        taskService.delete(id);
        return ResponseEntity.ok("Task deleted successfully!");
    }
}