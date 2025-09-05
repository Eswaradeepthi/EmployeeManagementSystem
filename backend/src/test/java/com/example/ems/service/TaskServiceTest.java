
package com.example.ems.service;

import com.example.ems.dto.TaskResponse;
import com.example.ems.exception.NotFoundException;
import com.example.ems.model.Task;
import com.example.ems.model.User;
import com.example.ems.repository.TaskRepository;
import com.example.ems.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class TaskServiceTest {
    private final TaskRepository taskRepo = Mockito.mock(TaskRepository.class);
    private final UserRepository userRepo = Mockito.mock(UserRepository.class);
    private final TaskService service = new TaskService(taskRepo, userRepo);

    @Test
    void assignTask_success(){
        User u = new User(2L, "Bob", "bob@ex.com", "Dev");
        when(userRepo.findById(2L)).thenReturn(Optional.of(u));
        when(taskRepo.save(any(Task.class))).thenAnswer(inv -> { Task t = inv.getArgument(0); t.setId(10L); return t; });
        Task t = service.assignTask(2L, "Title", "Desc");
        assertEquals(10L, t.getId());
        assertEquals("Title", t.getTitle());
        assertEquals(u, t.getAssignedTo());
    }

    @Test
    void assignTask_userNotFound(){
        when(userRepo.findById(99L)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> service.assignTask(99L, "T", "D"));
    }

    @Test
    void listTasks_mapsToResponse(){
        User u = new User(1L, "Alice", "alice@ex.com", "Admin");
        Task task = new Task(5L, "T1", "D1", "PENDING", u);
        when(taskRepo.findAll()).thenReturn(List.of(task));
        List<TaskResponse> res = service.listTasks();
        assertEquals(1, res.size());
        assertEquals(5L, res.get(0).getId());
        assertEquals(1L, res.get(0).getAssignedTo());
        assertEquals("Alice", res.get(0).getAssignedToName());
    }
}
