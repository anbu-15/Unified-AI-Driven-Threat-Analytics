package com.unifiedsecurity.threatanalytics.service;

import com.unifiedsecurity.threatanalytics.model.ApiLog;
import com.unifiedsecurity.threatanalytics.model.ThreatAlertMsg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class LogGeneratorService {

    @Autowired
    private ThreatAnalyzerService threatAnalyzerService;

    private Random random = new Random();

    private String[] endpoints = {"/login", "/admin/delete", "/pay/transfer", "/home"};
    private String[] methods = {"GET", "POST", "DELETE"};

    @Scheduled(fixedRate = 3000)
    public void generateLog() {

        ApiLog log = new ApiLog(
                endpoints[random.nextInt(endpoints.length)],
                methods[random.nextInt(methods.length)],
                random.nextBoolean() ? 200 : 500,
                "192.168.1." + random.nextInt(255),
                random.nextInt(2000)
        );

        threatAnalyzerService.analyze(log);
    }
}
