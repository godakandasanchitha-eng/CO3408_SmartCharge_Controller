// Author: Isuru Sanchitha Godakanda | Module: CO3408 Advanced Software Modelling
package com.smartcharge.legacy;

import java.util.ArrayList;
import java.util.List;

public class LegacyBillingService {
    private final List<Object> entries = new ArrayList<>();

    public void recordSession(String accountId, double kWh, long startMillis, long endMillis) {
        // TODO: Implement unsynchronized legacy session recording
    }

    public double getTotal(String accountId) {
        // TODO: Implement total energy/cost lookup for accountId
        return 0.0;
    }

    public int getEntryCount() {
        return entries.size();
    }
}
