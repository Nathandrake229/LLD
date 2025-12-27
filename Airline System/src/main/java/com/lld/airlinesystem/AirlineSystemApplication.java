package com.lld.airlinesystem;

public class AirlineSystemApplication {

    public static void main(String[] args) {
        AirlineSystem airlineSystem = new AirlineSystem(2);

        airlineSystem.addPlane(new Plane("P1", 100));
        airlineSystem.addPlane(new Plane("P2", 50));
        airlineSystem.addPlane(new Plane("P3", 80));

        airlineSystem.update();
        airlineSystem.update();
        airlineSystem.update();
    }
}
