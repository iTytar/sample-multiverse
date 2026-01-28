package com.example.common;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.ToString;

import java.io.Serializable;

/**
 * Shared model class that can be used across different modules in the application.
 * This class uses Lombok annotations to generate boilerplate code.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false)
@ToString
public class SharedModel implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String id;
    
    private String name;
    
    private String description;
    
    private String data;
    
    private boolean processed;
    
    // You can add more fields as needed for your specific use case
}