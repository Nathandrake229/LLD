package com.lld.airlinesystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AirstripTest {
    private Airstrip airstrip;
    private Plane plane;
    private static final int AIRSTRIP_ID = 1;

    @BeforeEach
    void setUp() {
        airstrip = new Airstrip(AIRSTRIP_ID);
        plane = new Plane("P1", 100);
    }

    @Test
    void testAirstripCreation() {
        assertNotNull(airstrip);
        assertEquals(AIRSTRIP_ID, airstrip.getId());
        assertTrue(airstrip.isAvailable());
    }

    @Test
    void testLandPlane() {
        airstrip.land(plane);
        assertFalse(airstrip.isAvailable());
    }

    @Test
    void testLandNullPlane() {
        assertThrows(IllegalArgumentException.class, () -> airstrip.land(null));
    }

    @Test
    void testTakeOff() {
        // First land a plane
        airstrip.land(plane);
        assertFalse(airstrip.isAvailable());
        
        // Then take off
        airstrip.takeOff();
        assertTrue(airstrip.isAvailable());
    }

    @Test
    void testTakeOffWhenAlreadyAvailable() {
        // Should not throw exception when taking off from an available airstrip
        assertDoesNotThrow(() -> airstrip.takeOff());
        assertTrue(airstrip.isAvailable());
    }

    @Test
    void testMultipleLandingsWithoutTakeoff() {
        // First landing should be successful
        airstrip.land(plane);
        assertFalse(airstrip.isAvailable());
        
        // Second landing attempt should throw an exception
        Plane anotherPlane = new Plane("P2", 50);
        assertThrows(IllegalStateException.class, () -> airstrip.land(anotherPlane));
    }
}
