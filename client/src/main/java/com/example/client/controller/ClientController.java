package com.example.client.controller;

import com.example.client.service.ClientService;
import com.example.common.SharedModel;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ClientController {
    private final ClientService service;
    
    @GetMapping("/fetch")
    public SharedModel getFetch() {
        return service.fetchModel("test");
    }

    @GetMapping("/process")
    public SharedModel getProcess() {
        SharedModel model = SharedModel.builder()
            .data("test process")
            .description("Description")
            .id("111")
            .name("test name")
            .processed(false)
            .build();
        return service.processModel(model);
    }
    
}