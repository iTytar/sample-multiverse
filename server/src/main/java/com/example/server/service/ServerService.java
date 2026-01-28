package com.example.server.service;

import com.example.common.SharedModel;
import org.springframework.stereotype.Service;

@Service
public class ServerService {
    
    public SharedModel processModel(SharedModel model) {
        if (model == null) {
            throw new IllegalArgumentException("Model cannot be null");
        }
        
        String processedData = model.getData();
        model.setData(processedData);
        model.setProcessed(true);
        
        return model;
    }
    
    public SharedModel createModel(String data) {
        SharedModel model = new SharedModel();
        model.setId(String.valueOf(System.currentTimeMillis()));
        model.setName("Sample Model");
        model.setDescription("This is a sample model for testing");
        model.setData(data);
        model.setProcessed(false);
        
        return model;
    }
    
}