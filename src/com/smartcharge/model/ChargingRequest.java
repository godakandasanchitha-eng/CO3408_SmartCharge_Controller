// Author: Isuru Sanchitha Godakanda | Module: CO3408 Advanced Software Modelling
package com.smartcharge.model;

public class ChargingRequest {
    private final String requestId;
    private final String accountId;
    private final int priority; // 1 (high) to 3 (low)
    private final double energyKwh;
    private final int chargingRateKw; // 7 or 22
    private final long arrivalTimestamp;

    public ChargingRequest(String requestId, String accountId, int priority,
                           double energyKwh, int chargingRateKw, long arrivalTimestamp) {
        this.requestId = requestId;
        this.accountId = accountId;
        this.priority = priority;
        this.energyKwh = energyKwh;
        this.chargingRateKw = chargingRateKw;
        this.arrivalTimestamp = arrivalTimestamp;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getAccountId() {
        return accountId;
    }

    public int getPriority() {
        return priority;
    }

    public double getEnergyKwh() {
        return energyKwh;
    }

    public int getChargingRateKw() {
        return chargingRateKw;
    }

    public long getArrivalTimestamp() {
        return arrivalTimestamp;
    }
}
