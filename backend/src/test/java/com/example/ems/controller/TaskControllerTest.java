
package com.example.ems.controller;

import com.example.ems.dto.AssignTaskRequest;
import com.example.ems.dto.TaskResponse;
import com.example.ems.model.Task;
import com.example.ems.service.TaskService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class TaskControllerTest {
    @Test
    void listTasks_returnsOk() throws Exception {
        TaskService svc = Mockito.mock(TaskService.class);
        when(svc.listTasks()).thenReturn(List.of());
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new TaskController(svc)).build();
        mvc.perform(get("/api/tasks"))
                .andExpect(status().isOk());
    }

    @Test
    void assignTask_returnsOk() throws Exception {
        TaskService svc = Mockito.mock(TaskService.class);
        when(svc.assignTask(any(Long.class), any(String.class), any(String.class))).thenReturn(new Task());
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new TaskController(svc)).build();
        //ObjectMapper om = new ObjectMapper();
        //String body = "{"userId":1,"title":"T","description":"D"}";

ObjectMapper om = new ObjectMapper();
AssignTaskRequest request = new AssignTaskRequest();
request.setUserId(1L);
request.setTitle("T");
request.setDescription("D");

String body = om.writeValueAsString(request);

        
        //String body = "{\"userId\":1,\"title\":\"T\",\"description\":\"D\"}";
        mvc.perform(post("/api/tasks/assign").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk());
    }
}
