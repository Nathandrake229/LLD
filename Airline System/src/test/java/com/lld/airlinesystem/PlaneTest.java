package com.lld.airlinesystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlaneTest {
    private Plane plane;
    private static final String PLANE_ID = "P1";
    private static final int INITIAL_FUEL = 100;

    @BeforeEach
    void setUp() {
        plane = new Plane(PLANE_ID, INITIAL_FUEL);
    }

    @Test
    void testPlaneCreation() {
        assertNotNull(plane);
        assertEquals(PLANE_ID, plane.getId());
        assertEquals(INITIAL_FUEL, plane.getFuel());
    }

    @Test
    void testSetFuel() {
        int newFuel = 50;
        plane.setFuel(newFuel);
        assertEquals(newFuel, plane.getFuel());
    }

    @Test
    void testSetFuelWithNegativeValue() {
        assertThrows(IllegalArgumentException.class, () -> plane.setFuel(-10));
    }

    @Test
    void testToString() {
        String expected = "Plane{id='" + PLANE_ID + "', fuel=" + INITIAL_FUEL + "}";
        assertEquals(expected, plane.toString());
    }

    @Test
    void testEqualsAndHashCode() {
        Plane samePlane = new Plane(PLANE_ID, INITIAL_FUEL);
        Plane differentPlane = new Plane("P2", 200);

        assertEquals(plane, samePlane);
        assertNotEquals(plane, differentPlane);
        assertEquals(plane.hashCode(), samePlane.hashCode());
    }
}
