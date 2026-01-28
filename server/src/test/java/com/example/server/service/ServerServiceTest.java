package com.example.server.service;

import com.example.common.SharedModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class ServerServiceTest {
    
    @Autowired
    private ServerService sampleService;
    
    @Test
    public void testProcessModel() {
        SharedModel model = new SharedModel();
        model.setId("1");
        model.setData("test data");
        
        SharedModel result = sampleService.processModel(model);
        assertNotNull(result);
        assertEquals("1", result.getId());
        assertNotNull(result.getData());
        assertTrue(result.isProcessed());
    }
    
    @Test
    public void testCreateModel() {
        SharedModel result = sampleService.createModel("test data");
        assertNotNull(result);
        assertNotNull(result.getId());
        assertEquals("test data", result.getData());
        assertFalse(result.isProcessed());
    }
}