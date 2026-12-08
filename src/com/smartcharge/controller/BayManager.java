// Author: Isuru Sanchitha Godakanda | Module: CO3408 Advanced Software Modelling
package com.smartcharge.controller;

public class BayManager {
    public static final int TOTAL_BAYS = 4;

    public BayManager() {
    }

    public int acquireBay() throws InterruptedException {
        // TODO: Acquire an available charging bay (1..TOTAL_BAYS)
        return -1;
    }

    public void releaseBay(int bayId) {
        // TODO: Release the specified charging bay
    }

    public int getAvailableBays() {
        // TODO: Return current count of available bays
        return 0;
    }
}
