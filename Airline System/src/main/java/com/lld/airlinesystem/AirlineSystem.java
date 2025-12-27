package com.lld.airlinesystem;

import java.util.ArrayList;
import java.util.List;

public class AirlineSystem {
    private final AirTrafficControl atc;
    private final List<Airstrip> airstrips;

    public AirlineSystem(int numberOfAirstrips) {
        this.atc = new AirTrafficControl();
        this.airstrips = new ArrayList<>();
        for (int i = 0; i < numberOfAirstrips; i++) {
            airstrips.add(new Airstrip(i));
        }
    }

    public void addPlane(Plane plane) {
        atc.addPlaneToQueue(plane);
    }

    public void landPlanes() {
        for (Airstrip airstrip : airstrips) {
            if (airstrip.isAvailable() && !atc.isQueueEmpty()) {
                Plane plane = atc.getNextPlaneToLand();
                airstrip.land(plane);
                System.out.println("Plane " + plane.getId() + " has landed on airstrip " + airstrip.getId());
            }
        }
    }

    public void update() {
        landPlanes();
    }
}
