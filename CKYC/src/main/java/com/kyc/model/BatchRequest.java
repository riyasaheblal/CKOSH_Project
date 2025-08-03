package com.kyc.model;

import org.springframework.stereotype.Component;

@Component
public class BatchRequest {
    private String token;
    private String batchId;

    // Getters and setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getBatchId() {
        return batchId;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }
}

