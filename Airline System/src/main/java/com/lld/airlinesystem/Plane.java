package com.lld.airlinesystem;

public class Plane {
    private String id;
    private int fuel;

    public Plane(String id, int fuel) {
        this.id = id;
        this.fuel = fuel;
    }

    public String getId() {
        return id;
    }

    public int getFuel() {
        return fuel;
    }

    public void setFuel(int fuel) {
        this.fuel = fuel;
    }

    @Override
    public String toString() {
        return "Plane{" +
                "id='" + id + '\'' +
                ", fuel=" + fuel +
                '}';
    }
}
