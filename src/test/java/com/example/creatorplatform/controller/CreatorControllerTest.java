package com.example.creatorplatform.controller;

import com.example.creatorplatform.dto.CreatorDto;
import com.example.creatorplatform.service.CreatorService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CreatorController.class)
class CreatorControllerTest {

  @Autowired private MockMvc mockMvc;
  @MockitoBean private CreatorService service;

  @Test
  void findAll_returns200() throws Exception {
    when(service.findAll(any(Pageable.class))).thenReturn(Page.empty());
    mockMvc.perform(get("/api/creators"))
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"));
  }
}
