package com.unifiedsecurity.threatanalytics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ThreatAnalyticsApplication {

	public static void main(String[] args) {
		SpringApplication.run(ThreatAnalyticsApplication.class, args);
	}

}
