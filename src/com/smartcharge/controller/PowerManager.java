// Author: Isuru Sanchitha Godakanda | Module: CO3408 Advanced Software Modelling
package com.smartcharge.controller;

public class PowerManager {
    public static final double MAX_POWER_KW = 60.0;

    public PowerManager() {
    }

    public void allocatePower(double requestedKw) throws InterruptedException {
        // TODO: Allocate requested kW from the 60.0 kW power budget
    }

    public void releasePower(double allocatedKw) {
        // TODO: Release allocated kW back to the power budget
    }

    public double getAvailablePowerKw() {
        // TODO: Return remaining available power in kW
        return 0.0;
    }
}
