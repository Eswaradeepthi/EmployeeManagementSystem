
package com.example.ems.controller;

import com.example.ems.model.User;
import com.example.ems.service.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class UserControllerTest {
    @Test
    void listUsers_returnsJsonArray() throws Exception {
        UserService svc = Mockito.mock(UserService.class);
        when(svc.listUsers()).thenReturn(List.of(new User(1L, "A", "a@x", "R")));
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new UserController(svc)).build();
        mvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
    }
}
