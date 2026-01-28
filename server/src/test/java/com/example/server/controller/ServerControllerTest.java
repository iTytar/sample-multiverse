package com.example.server.controller;

import com.example.common.SharedModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class ServerControllerTest {
    
    @Autowired
    private ServerController sampleController;
    
    @Test
    public void testFetch() {
        System.out.println("testFetch()...");
        SharedModel result = sampleController.fetch("test");
        assertNotNull(result.getData());
        assertFalse(result.isProcessed());
        assertNotNull(result);
        assertNotNull(result.getId());
        assertNotNull(result.getData());
        assertFalse(result.isProcessed());
    }
    
    @Test
    public void testProcess() {
        System.out.println("testProcess()...");
        SharedModel model = new SharedModel();
        model.setId("1");
        model.setData("test data");
        
        SharedModel result = sampleController.process(model);
        assertTrue(result.isProcessed());
        assertNotNull(result);
        assertEquals("1", result.getId());
        assertNotNull(result.getData());
        assertTrue(result.isProcessed());
    }
}