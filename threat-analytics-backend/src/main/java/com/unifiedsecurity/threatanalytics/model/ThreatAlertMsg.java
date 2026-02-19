package com.unifiedsecurity.threatanalytics.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ThreatAlertMsg {
    private String type; // "HYBRID_THREAT", "API_ANOMALY", etc.
    private double riskScore; // 0.0 to 1.0
    private String details;
    private String timestamp;

    public ThreatAlertMsg(String type, String details, double riskScore, String timestamp) {
        this.type = type;
        this.riskScore = riskScore;
        this.details = details;
        this.timestamp = timestamp;
    }

    public ThreatAlertMsg(String type, double riskScore, String details, String timestamp) {
        this.type = type;
        this.riskScore = riskScore;
        this.details = details;
        this.timestamp = timestamp;
    }

    public ThreatAlertMsg(String suspiciousApiActivity, String s, double riskScore) {
        this.type = suspiciousApiActivity;
        this.details = s;
        this.riskScore = riskScore;
    }

}