package com.unifiedsecurity.threatanalytics.service;

import com.unifiedsecurity.threatanalytics.model.ApiLog;
import com.unifiedsecurity.threatanalytics.model.ThreatAlertMsg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class ThreatAnalyzerService {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    private Random random = new Random();

    public void analyze(ApiLog log) {

        double riskScore = calculateRisk(log);

        // For debugging - print to console
        System.out.println("Calculated Risk Score: " + riskScore);

        // Send alert only if risk is medium or high
        if (riskScore > 0.4) {

            ThreatAlertMsg alert = new ThreatAlertMsg(
                    "Suspicious API Activity",
                    "Endpoint: " + log.getEndpoint()
                            + " | IP: " + log.getSourceIp()
                            + " | Status: " + log.getResponseCode()
                            + " | Latency: " + log.getLatency() + "ms",
                    riskScore,
                    LocalDateTime.now().toString()
            );

            // Send to WebSocket topic
            messagingTemplate.convertAndSend("/topic/alerts", alert);

            System.out.println("Alert sent to WebSocket!");
        }
    }

    private double calculateRisk(ApiLog log) {

        double score = 0.0;

        if (log.getResponseCode() == 500)
            score += 0.4;

        if (log.getLatency() > 1500)
            score += 0.3;

        if (log.getEndpoint().contains("admin"))
            score += 0.4;

        return Math.min(score, 1.0);
    }
}
