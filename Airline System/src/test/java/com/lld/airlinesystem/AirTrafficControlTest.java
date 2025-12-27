package com.lld.airlinesystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;

class AirTrafficControlTest {
    private AirTrafficControl atc;
    private Plane plane1;
    private Plane plane2;
    private Plane plane3;

    @BeforeEach
    void setUp() {
        atc = new AirTrafficControl();
        // Planes with different fuel levels to test priority
        plane1 = new Plane("P1", 100);  // Highest fuel
        plane2 = new Plane("P2", 50);   // Medium fuel
        plane3 = new Plane("P3", 10);   // Lowest fuel (highest priority)
    }

    @Test
    void testAddPlaneToQueue() {
        assertTrue(atc.isQueueEmpty());
        atc.addPlaneToQueue(plane1);
        assertFalse(atc.isQueueEmpty());
    }

    @Test
    void testAddNullPlane() {
        assertThrows(NullPointerException.class, () -> atc.addPlaneToQueue(null));
    }

    @Test
    void testGetNextPlaneToLandWhenEmpty() {
        assertThrows(NoSuchElementException.class, () -> atc.getNextPlaneToLand());
    }

    @Test
    void testGetNextPlaneToLandPriority() {
        // Add planes out of order
        atc.addPlaneToQueue(plane1);  // 100 fuel
        atc.addPlaneToQueue(plane3);  // 10 fuel (should be first)
        atc.addPlaneToQueue(plane2);  // 50 fuel (should be second)

        // Should return planes in order of lowest fuel first
        assertEquals(plane3, atc.getNextPlaneToLand());  // 10 fuel
        assertEquals(plane2, atc.getNextPlaneToLand());  // 50 fuel
        assertEquals(plane1, atc.getNextPlaneToLand());  // 100 fuel
        assertTrue(atc.isQueueEmpty());
    }

    @Test
    void testIsQueueEmpty() {
        assertTrue(atc.isQueueEmpty());
        atc.addPlaneToQueue(plane1);
        assertFalse(atc.isQueueEmpty());
        atc.getNextPlaneToLand();
        assertTrue(atc.isQueueEmpty());
    }

    @Test
    void testMultiplePlanesSameFuel() {
        Plane plane4 = new Plane("P4", 10);  // Same fuel as plane3
        atc.addPlaneToQueue(plane3);
        atc.addPlaneToQueue(plane4);
        
        // With same fuel, should return in FIFO order
        assertEquals(plane3, atc.getNextPlaneToLand());
        assertEquals(plane4, atc.getNextPlaneToLand());
    }
}
