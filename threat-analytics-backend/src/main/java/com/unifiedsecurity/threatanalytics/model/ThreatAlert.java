package com.unifiedsecurity.threatanalytics.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class ThreatAlert {

    private String message;
    private String severity;

    public ThreatAlert() {}

    public ThreatAlert(String message, String severity) {
        this.message = message;
        this.severity = severity;
    }

}
