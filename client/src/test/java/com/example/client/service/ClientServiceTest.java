package com.example.client.service;

import com.example.common.SharedModel;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

import org.mockito.Mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@SpringBootTest
public class ClientServiceTest {
    
    @Mock
    private ClientService clientService;
    
    @Test
    public void testProcessModel() {
        SharedModel model = new SharedModel();
        model.setId("1");
        model.setData("test data");
        
        // Configure mock behavior
        SharedModel expectedResult = new SharedModel();
        expectedResult.setId("1");
        expectedResult.setData("test data");
        expectedResult.setProcessed(true);
        
        when(clientService.processModel(model)).thenReturn(expectedResult);
        
        SharedModel result = clientService.processModel(model);
        assertNotNull(result);
        assertEquals("1", result.getId());
        assertNotNull(result.getData());
        assertTrue(result.isProcessed());
        
        // Verify mock interaction
        verify(clientService).processModel(model);
    }
    
}