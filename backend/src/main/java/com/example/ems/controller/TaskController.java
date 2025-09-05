
package com.example.ems.controller;

import com.example.ems.dto.AssignTaskRequest;
import com.example.ems.dto.TaskResponse;
import com.example.ems.model.Task;
import com.example.ems.model.User;
import com.example.ems.repository.TaskRepository;
import com.example.ems.repository.UserRepository;
import com.example.ems.service.TaskService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/tasks")
@CrossOrigin("http://localhost:5173")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

@GetMapping
public ResponseEntity<List<Task>> listTasks() {
    List<Task> tasks = taskRepository.findAll();
    return ResponseEntity.ok(tasks);
}


    @PostMapping("/assign")
    public ResponseEntity<TaskResponse> assignTask(@RequestBody AssignTaskRequest request) {
        User user = userRepository.findById(request.getUserId())
            .orElseThrow(() -> new RuntimeException("User not found"));

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setAssignedTo(user);
        task.setStatus("PENDING");

        Task savedTask = taskRepository.save(task);

        TaskResponse response = new TaskResponse(
            savedTask.getId(),
            savedTask.getTitle(),
            savedTask.getDescription(),
            savedTask.getStatus(),
            user.getId(),
            user.getName()
        );

        return ResponseEntity.ok(response);
    }
}
