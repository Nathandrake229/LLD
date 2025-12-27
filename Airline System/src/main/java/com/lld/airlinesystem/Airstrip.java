package com.lld.airlinesystem;

public class Airstrip {
    private final int id;
    private boolean isAvailable;
    private Plane plane;

    public Airstrip(int id) {
        this.id = id;
        this.isAvailable = true;
        this.plane = null;
    }

    public int getId() {
        return id;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void land(Plane plane) {
        this.plane = plane;
        this.isAvailable = false;
    }

    public void takeOff() {
        this.plane = null;
        this.isAvailable = true;
    }
}
