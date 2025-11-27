package com.unifiedsecurity.threatanalytics.model;

import lombok.Data;

@Data
public class ApiLog {
    private String timestamp;
    private String endpoint;
    private String method;
    private int responseCode;
    private String sourceIp;
    private int latency; // in ms
}