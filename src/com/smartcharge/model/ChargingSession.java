// Author: Isuru Sanchitha Godakanda | Module: CO3408 Advanced Software Modelling
package com.smartcharge.model;

public class ChargingSession {
    private final String sessionId;
    private final ChargingRequest request;
    private final int bayId;
    private long startMillis;
    private long endMillis;
    private String status;

    public ChargingSession(String sessionId, ChargingRequest request, int bayId,
                           long startMillis, long endMillis, String status) {
        this.sessionId = sessionId;
        this.request = request;
        this.bayId = bayId;
        this.startMillis = startMillis;
        this.endMillis = endMillis;
        this.status = status;
    }

    public String getSessionId() {
        return sessionId;
    }

    public ChargingRequest getRequest() {
        return request;
    }

    public int getBayId() {
        return bayId;
    }

    public long getStartMillis() {
        return startMillis;
    }

    public void setStartMillis(long startMillis) {
        this.startMillis = startMillis;
    }

    public long getEndMillis() {
        return endMillis;
    }

    public void setEndMillis(long endMillis) {
        this.endMillis = endMillis;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
