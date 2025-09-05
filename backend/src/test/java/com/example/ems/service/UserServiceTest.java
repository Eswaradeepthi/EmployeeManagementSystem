
package com.example.ems.service;

import com.example.ems.exception.BadRequestException;
import com.example.ems.exception.NotFoundException;
import com.example.ems.model.User;
import com.example.ems.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class UserServiceTest {
    private final UserRepository repo = Mockito.mock(UserRepository.class);
    private final UserService service = new UserService(repo);

    @Test
    void addUser_success(){
        User u = new User(null, "John", "john@ex.com", "Dev");
        when(repo.existsByEmail("john@ex.com")).thenReturn(false);
        when(repo.save(any(User.class))).thenAnswer(inv -> { User x = inv.getArgument(0); x.setId(1L); return x; });
        User saved = service.addUser(u);
        assertNotNull(saved.getId());
        verify(repo).save(any(User.class));
    }

    @Test
    void addUser_duplicateEmail(){
        User u = new User(null, "John", "john@ex.com", "Dev");
        when(repo.existsByEmail("john@ex.com")).thenReturn(true);
        assertThrows(BadRequestException.class, () -> service.addUser(u));
    }

    @Test
    void deleteUser_success(){
        when(repo.existsById(5L)).thenReturn(true);
        service.deleteUser(5L);
        verify(repo).deleteById(5L);
    }

    @Test
    void deleteUser_notFound(){
        when(repo.existsById(99L)).thenReturn(false);
        assertThrows(NotFoundException.class, () -> service.deleteUser(99L));
    }

    @Test
    void listUsers_returnsAll(){
        when(repo.findAll()).thenReturn(List.of(new User(1L, "A", "a@x", "R")));
        assertEquals(1, service.listUsers().size());
    }
}
