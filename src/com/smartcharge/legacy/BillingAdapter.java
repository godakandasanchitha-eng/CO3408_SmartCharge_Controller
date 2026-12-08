// Author: Isuru Sanchitha Godakanda | Module: CO3408 Advanced Software Modelling
package com.smartcharge.legacy;

public class BillingAdapter {
    private final LegacyBillingService legacyBillingService;

    public BillingAdapter(LegacyBillingService legacyBillingService) {
        this.legacyBillingService = legacyBillingService;
    }

    public void recordSession(String accountId, double kWh, long startMillis, long endMillis) {
        // TODO: Thread-safe delegation to LegacyBillingService
    }

    public double getTotal(String accountId) {
        // TODO: Thread-safe delegation to LegacyBillingService
        return 0.0;
    }

    public int getEntryCount() {
        // TODO: Thread-safe delegation to LegacyBillingService
        return 0;
    }
}
