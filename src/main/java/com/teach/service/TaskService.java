package com.teach.service;

import com.teach.domain.TaskStatus;
import com.teach.dto.req.TaskReqDTO;
import com.teach.model.Task;
import com.teach.model.User;
import com.teach.repository.TaskRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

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
}