package com.example.client.service;

import com.example.common.SharedModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ClientService {
    
    private final String serverApiUrl;
    private final RestTemplate restTemplate;
    
    public ClientService(@Value("${server.api.url}") String serverApiUrl) {
        this.serverApiUrl = serverApiUrl;
        this.restTemplate = new RestTemplate();
    }
    
    public SharedModel fetchModel(String data) {
        String serverUrl = serverApiUrl + "/fetch?date="+data;
        return restTemplate.getForObject(serverUrl, SharedModel.class);
    }
    
    public SharedModel processModel(SharedModel model) {
        String serverUrl = serverApiUrl + "/process";
        return restTemplate.postForObject(serverUrl, model, SharedModel.class);
    }
    
}