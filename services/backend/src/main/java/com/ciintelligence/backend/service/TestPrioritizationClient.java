package com.ciintelligence.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class TestPrioritizationClient {

    private final RestClient restClient;

    public TestPrioritizationClient() {
        this.restClient = RestClient.builder()
                .baseUrl("http://127.0.0.1:8001")
                .build();
    }

    public Object prioritize(List<Map<String, Object>> tests) {
        return restClient.post()
                .uri("/prioritize")
                .body(tests)
                .retrieve()
                .body(Object.class);
    }
}