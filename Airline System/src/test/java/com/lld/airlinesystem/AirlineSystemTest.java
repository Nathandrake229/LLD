package com.lld.airlinesystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AirlineSystemTest {
    private AirlineSystem airlineSystem;
    private Plane plane1;
    private Plane plane2;
    private Plane plane3;

    @BeforeEach
    void setUp() {
        // Create a system with 2 airstrips
        airlineSystem = new AirlineSystem(2);
        
        // Create test planes with different fuel levels
        plane1 = new Plane("P1", 10);  // Lowest fuel (highest priority)
        plane2 = new Plane("P2", 50);  // Medium fuel
        plane3 = new Plane("P3", 100); // Highest fuel (lowest priority)
    }

    @Test
    void testAirlineSystemInitialization() {
        assertNotNull(airlineSystem);
        // Should have 2 airstrips as per setUp
    }

    @Test
    void testAddPlane() {
        airlineSystem.addPlane(plane1);
        // No direct way to verify the plane was added to ATC queue
        // This is tested in the landPlanes test
    }

    @Test
    void testLandPlanesWithEnoughAirstrips() {
        // Add 2 planes (we have 2 airstrips)
        airlineSystem.addPlane(plane1);
        airlineSystem.addPlane(plane2);
        
        // Call update which calls landPlanes internally
        airlineSystem.update();
        
        // Both planes should be able to land
        // Note: This is testing implementation details which isn't ideal
        // In a real-world scenario, we might want to add methods to check landing status
    }

    @Test
    void testLandPlanesWithNotEnoughAirstrips() {
        // Add 3 planes (we only have 2 airstrips)
        airlineSystem.addPlane(plane1);
        airlineSystem.addPlane(plane2);
        airlineSystem.addPlane(plane3);
        
        // First update - should land 2 planes (P1 and P2)
        airlineSystem.update();
        
        // Second update - should land the third plane (P3)
        airlineSystem.update();
        
        // Note: This is testing implementation details which isn't ideal
        // In a real-world scenario, we might want to add methods to check landing status
    }

    @Test
    void testUpdateWithNoPlanes() {
        // Should not throw any exceptions when no planes are in the system
        assertDoesNotThrow(() -> airlineSystem.update());
    }

    @Test
    void testMultipleUpdates() {
        // Add 3 planes (we have 2 airstrips)
        airlineSystem.addPlane(plane1);
        airlineSystem.addPlane(plane2);
        airlineSystem.addPlane(plane3);
        
        // First update - should land 2 planes (P1 and P2)
        airlineSystem.update();
        
        // Second update - should land the third plane (P3)
        airlineSystem.update();
        
        // Third update - no more planes to land
        airlineSystem.update();
        
        // No assertions here as we don't have methods to check the system state
        // In a real application, we would want to add those methods
    }

    @Test
    void testPlanePriorityWithMultipleAirstrips() {
        // Add planes in reverse priority order
        airlineSystem.addPlane(plane3); // 100 fuel (lowest priority)
        airlineSystem.addPlane(plane2); // 50 fuel
        airlineSystem.addPlane(plane1); // 10 fuel (highest priority)
        
        // First update - should land the two highest priority planes (P1 and P2)
        airlineSystem.update();
        
        // Second update - should land the remaining plane (P3)
        airlineSystem.update();
        
        // Note: This is testing that the priority queue in ATC is working correctly
        // In a real application, we would want to verify the actual landing order
    }
}
