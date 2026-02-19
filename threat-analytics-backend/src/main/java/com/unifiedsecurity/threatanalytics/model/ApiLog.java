package com.unifiedsecurity.threatanalytics.model;

public class ApiLog {

    private String endpoint;
    private String method;
    private int responseCode;
    private String sourceIp;
    private int latency;

    public ApiLog() {}

    public ApiLog(String endpoint, String method, int responseCode, String sourceIp, int latency) {
        this.endpoint = endpoint;
        this.method = method;
        this.responseCode = responseCode;
        this.sourceIp = sourceIp;
        this.latency = latency;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public int getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(int responseCode) {
        this.responseCode = responseCode;
    }

    public String getSourceIp() {
        return sourceIp;
    }

    public void setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
    }

    public int getLatency() {
        return latency;
    }

    public void setLatency(int latency) {
        this.latency = latency;
    }
}
