package com.lld.airlinesystem;

import java.util.Comparator;
import java.util.PriorityQueue;

public class AirTrafficControl {
    private PriorityQueue<Plane> landingQueue;

    public AirTrafficControl() {
        this.landingQueue = new PriorityQueue<>(Comparator.comparingInt(Plane::getFuel));
    }

    public void addPlaneToQueue(Plane plane) {
        landingQueue.add(plane);
    }

    public Plane getNextPlaneToLand() {
        return landingQueue.poll();
    }

    public boolean isQueueEmpty() {
        return landingQueue.isEmpty();
    }
}
