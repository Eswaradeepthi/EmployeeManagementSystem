
package com.example.ems.service;

import com.example.ems.dto.TaskResponse;
import com.example.ems.exception.NotFoundException;
import com.example.ems.model.Task;
import com.example.ems.model.User;
import com.example.ems.repository.TaskRepository;
import com.example.ems.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository){
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public Task assignTask(Long userId, String title, String description){
        User user = userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found: " + userId));
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus("PENDING");
        task.setAssignedTo(user);
        return taskRepository.save(task);
    }

    public List<TaskResponse> listTasks(){
        return taskRepository.findAll().stream()
                .map(t -> new TaskResponse(
                        t.getId(),
                        t.getTitle(),
                        t.getDescription(),
                        t.getStatus(),
                        t.getAssignedTo() != null ? t.getAssignedTo().getId() : null,
                        t.getAssignedTo() != null ? t.getAssignedTo().getName() : null
                ))
                .collect(Collectors.toList());
    }
}
