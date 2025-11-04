package com.thebigbugtheory.finalproject.valorantapi.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ValorantClient {
    private static final String apiUrl = "https://valorant-api.com/v1";
    private final RestTemplate restTemplate;

    @Autowired
    public ValorantClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getAgents() {
        String url = "https://valorant-api.com/v1/agents";
        ResponseEntity<String> response = this.restTemplate.getForEntity(url, String.class, new Object[0]);
        return (String)response.getBody();
    }
}