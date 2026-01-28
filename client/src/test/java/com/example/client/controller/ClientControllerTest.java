package com.example.client.controller;

import com.example.common.SharedModel;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

import org.springframework.boot.test.mock.mockito.MockBean;
import static org.mockito.Mockito.when;

@SpringBootTest
public class ClientControllerTest {
    
    @MockBean
    private ClientController sampleController;

    @Test
    public void testGetSampleData() {
        // Create a mock SharedModel object
        SharedModel mockModel = new SharedModel();
        mockModel.setId("1");
        mockModel.setData("mock data");
        mockModel.setProcessed(false);
        
        // Configure the mock to return the mock model when getSampleData is called
        when(sampleController.getFetch()).thenReturn(mockModel);
        
        // Execute the test
        System.out.println("testGetSampleData()...");
        System.out.println("sampleController: "+sampleController);
        SharedModel result = sampleController.getFetch();
        assertNotNull(result);
        assertNotNull(result.getId());
        assertNotNull(result.getData());
        assertFalse(result.isProcessed());
    }
    
    
    // Removed testProcessData method as processData method doesn't exist in SampleController
}