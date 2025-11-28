package com.unifiedsecurity.threatanalytics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
//@EnableKafka
//@ComponentScan(basePackages = "com.unifiedsecurity.threatanalytics")
public class ThreatAnalyticsApplication {

	public static void main(String[] args) {
		SpringApplication.run(ThreatAnalyticsApplication.class, args);
	}

}
