// Author: Isuru Sanchitha Godakanda | Module: CO3408 Advanced Software Modelling
package com.smartcharge.controller;

import com.smartcharge.legacy.BillingAdapter;
import com.smartcharge.model.ChargingRequest;

public class SmartChargeController {
    private final BayManager bayManager;
    private final PowerManager powerManager;
    private final BillingAdapter billingAdapter;

    public SmartChargeController(BayManager bayManager, PowerManager powerManager,
                                 BillingAdapter billingAdapter) {
        this.bayManager = bayManager;
        this.powerManager = powerManager;
        this.billingAdapter = billingAdapter;
    }

    public void submitRequest(ChargingRequest request) {
        // TODO: Enqueue charging request for priority scheduling
    }

    public void start() {
        // TODO: Start scheduler and worker pool execution
    }

    public void shutdown() {
        // TODO: Gracefully shut down controller and worker pool
    }
}
