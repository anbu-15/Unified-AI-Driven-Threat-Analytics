package com.unifiedsecurity.threatanalytics.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.unifiedsecurity.threatanalytics.model.ApiLog;
import com.unifiedsecurity.threatanalytics.model.ThreatAlertMsg;
import com.unifiedsecurity.threatanalytics.model.UserLog;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class ThreatDetectionService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Value("${app.python-service-url}")
    private String pythonServiceUrl;

    // 1. Listen for API Logs
    @KafkaListener(topics = "${app.topics.api-logs}", groupId = "threat-analytics-group")
    public void consumeApiLogs(String message) {
        try {
            ApiLog logData = objectMapper.readValue(message, ApiLog.class);
            log.info("Received API Log: {}", logData);

            // Call Python for analysis
            double anomalyScore = getAnomalyScore(logData, "api");

            if (anomalyScore > 0.7) {
                triggerAlert("API_ANOMALY", anomalyScore, "High latency or unusual endpoint detected: " + logData.getEndpoint());
            }

        } catch (Exception e) {
            log.error("Error processing API log", e);
        }
    }

    // 2. Listen for User Logs
    @KafkaListener(topics = "${app.topics.user-logs}", groupId = "threat-analytics-group")
    public void consumeUserLogs(String message) {
        try {
            UserLog logData = objectMapper.readValue(message, UserLog.class);
            log.info("Received User Log: {}", logData);

            // Call Python for analysis
            double anomalyScore = getAnomalyScore(logData, "user");

            if (anomalyScore > 0.8) {
                triggerAlert("INSIDER_THREAT", anomalyScore, "Suspicious user action detected: " + logData.getAction());
            }

        } catch (Exception e) {
            log.error("Error processing User log", e);
        }
    }

//    // 3. Helper to call Python Microservice
//    private double getAnomalyScore(Object logData, String type) {
//        try {
//            Map<String, Object> request = new HashMap<>();
//            request.put("type", type);
//            request.put("data", logData);
//
//            // In a real scenario, this returns a JSON with "score".
//            // For now, we simulate a response or expect the Python API to return a double.
//            // Map response = restTemplate.postForObject(pythonServiceUrl, request, Map.class);
//            // return (double) response.get("score");
//
//            // Mocking logic for testing connection without Python running yet:
//            return Math.random();
//
//        } catch (Exception e) {
//            log.warn("Could not connect to Python ML Service: {}", e.getMessage());
//            return 0.0;
//        }
//    }

    // 4. Push Alert to Dashboard
    private void triggerAlert(String type, double score, String details) {
        ThreatAlertMsg alert = new ThreatAlertMsg(type, score, details, Instant.now().toString());
        log.warn("🚨 THREAT DETECTED: {}", alert);

        // Push to WebSocket (The dashboard is subscribed to /topic/alerts)
        messagingTemplate.convertAndSend("/topic/alerts", alert);
    }

    // 3. Helper to call Python Microservice
    private double getAnomalyScore(Object logData, String type) {
        try {
            Map<String, Object> request = new HashMap<>();
            request.put("type", type);
            request.put("data", logData);

            // ✅ REAL INTEGRATION: Call Python API
            Map response = restTemplate.postForObject(pythonServiceUrl, request, Map.class);

            // Extract score safely
            if (response != null && response.containsKey("score")) {
                Object scoreObj = response.get("score");
                if (scoreObj instanceof Number) {
                    return ((Number) scoreObj).doubleValue();
                }
            }
            return 0.0; // Default safe if python returns weird data

        } catch (Exception e) {
            log.warn("Could not connect to Python ML Service: {}", e.getMessage());
            return 0.0; // Fail safe
        }
    }
}