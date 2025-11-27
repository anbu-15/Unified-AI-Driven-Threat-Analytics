package com.unifiedsecurity.threatanalytics.model;

import lombok.Data;

@Data
public class UserLog {
    private String timestamp;
    private String username;
    private String action; // e.g., LOGIN, FILE_ACCESS
    private String deviceId;
    private String location;
}