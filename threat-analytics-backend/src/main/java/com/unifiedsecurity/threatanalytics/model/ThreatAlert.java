package com.unifiedsecurity.threatanalytics.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ThreatAlert {
    private String type; // "HYBRID_THREAT", "API_ANOMALY", etc.
    private double riskScore; // 0.0 to 1.0
    private String details;
    private String timestamp;
}