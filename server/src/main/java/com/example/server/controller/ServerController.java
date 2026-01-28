package com.example.server.controller;

import com.example.common.SharedModel;
import com.example.server.service.ServerService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ServerController {
    private final ServerService service;
    
    @PostMapping("/process")
    public SharedModel process(@RequestBody SharedModel model) {
        return service.processModel(model);
    }
    
    @GetMapping("/fetch")
    public SharedModel fetch(@RequestParam String data) {
        return service.createModel(data);
    }
    
}