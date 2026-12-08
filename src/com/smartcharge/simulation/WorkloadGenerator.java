// Author: Isuru Sanchitha Godakanda | Module: CO3408 Advanced Software Modelling
package com.smartcharge.simulation;

import com.smartcharge.model.ChargingRequest;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class WorkloadGenerator {
    private final Random random;

    public WorkloadGenerator(long seed) {
        this.random = new Random(seed);
    }

    public List<ChargingRequest> generateRequests(int count) {
        // TODO: Generate >= 200 seeded ChargingRequest instances
        return Collections.emptyList();
    }
}
