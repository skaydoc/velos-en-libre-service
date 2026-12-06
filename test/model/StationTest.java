package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Station class.
 */
public class StationTest {
    private Station station;
    private Bike bike1;
    private Bike bike2;
    private Bike bike3;

    @BeforeEach
    void setUp() {
        station = new Station("ST-001", 15);
        bike1 = new Bike("BIKE-001", BikeType.CLASSIC, BikeType.CLASSIC.getBaseCost());
        bike2 = new Bike("BIKE-002", BikeType.ELECTRIC, BikeType.ELECTRIC.getBaseCost());
        bike3 = new Bike("BIKE-003", BikeType.FOLDING, BikeType.FOLDING.getBaseCost());
    }

    @Test
    void testStationCreation() {
        assertEquals("ST-001", station.getId());
        assertEquals(15, station.getCapacity());
        assertEquals(15, station.getAvailableSlots());
    }

    @Test
    void testStationCapacityValidation() {
        assertThrows(IllegalArgumentException.class, () -> new Station("ST-002", 5));
        assertThrows(IllegalArgumentException.class, () -> new Station("ST-003", 25));
    }

    @Test
    void testAddVehicle() {
        assertTrue(station.addVehicle(bike1));
        assertEquals(1, station.getVehicles().size());
        assertEquals(14, station.getAvailableSlots());
    }

    @Test
    void testAddMultipleVehicles() {
        assertTrue(station.addVehicle(bike1));
        assertTrue(station.addVehicle(bike2));
        assertTrue(station.addVehicle(bike3));
        assertEquals(3, station.getVehicles().size());
        assertEquals(12, station.getAvailableSlots());
    }

    @Test
    void testRemoveVehicle() {
        station.addVehicle(bike1);
        assertTrue(station.removeVehicle(bike1));
        assertEquals(0, station.getVehicles().size());
    }

    @Test
    void testStationFull() {
        for (int i = 0; i < 15; i++) {
            Bike b = new Bike("BIKE-" + i, BikeType.CLASSIC, 5.0);
            station.addVehicle(b);
        }
        assertEquals(0, station.getAvailableSlots());
        assertFalse(station.addVehicle(new Bike("BIKE-FULL", BikeType.CLASSIC, 5.0)));
    }

    @Test
    void testCriticalStation() {
        station.incrementEmptyCounter();
        station.incrementEmptyCounter();
        assertTrue(station.isCritical());
    }

    @Test
    void testCounterReset() {
        station.incrementEmptyCounter();
        station.addVehicle(bike1);
        assertEquals(0, station.getEmptyCounter());
    }

    @Test
    void testGetAvailableVehicles() {
        station.addVehicle(bike1);
        station.addVehicle(bike2);
        
        bike1.setState(VehicleState.BORROWED);
        
        assertEquals(1, station.getAvailableVehicles().size());
        assertTrue(station.getAvailableVehicles().contains(bike2));
    }
}
