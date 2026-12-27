package com.teach.service;

import com.teach.domain.TaskStatus;
import com.teach.dto.req.TaskPatchReqDTO;
import com.teach.dto.req.TaskReqDTO;
import com.teach.dto.res.TaskResDTO;
import com.teach.model.Task;
import com.teach.model.User;
import com.teach.repository.TaskRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void create(TaskReqDTO data) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        Task task = new Task(
                data.description(),
                TaskStatus.PENDING,
                data.title(),
                user
        );

        taskRepository.save(task);
    }

    public List<TaskResDTO> findAll() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        return taskRepository.findByUserId(user.getId())
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<TaskResDTO> findByStatus(TaskStatus status) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        return taskRepository.findByUserIdAndStatus(user.getId(), status)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public void update(Long id, TaskPatchReqDTO data) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));

        if (!task.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Task not found");
        }

        if (data.title() != null) {
            task.setTitle(data.title());
        }

        if (data.description() != null) {
            task.setDescription(data.description());
        }

        if (data.status() != null) {
            task.setStatus(data.status());
        }

        taskRepository.save(task);
    }

    public TaskResDTO findById(Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));

        if (!task.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Task not found");
        }

        return convertToDTO(task);
    }

    public void delete(Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));

        if (!task.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Task not found");
        }

        taskRepository.delete(task);
    }

    private TaskResDTO convertToDTO(Task task) {
        return new TaskResDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus()
        );
    }
}