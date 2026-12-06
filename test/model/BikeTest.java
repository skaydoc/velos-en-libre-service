package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Bike class.
 */
public class BikeTest {
    private Bike bike;
    private Bike electricBike;
    private Bike foldingBike;

    @BeforeEach
    void setUp() {
        bike = new Bike("BIKE-001", BikeType.CLASSIC, BikeType.CLASSIC.getBaseCost());
        electricBike = new Bike("BIKE-002", BikeType.ELECTRIC, BikeType.ELECTRIC.getBaseCost());
        foldingBike = new Bike("BIKE-003", BikeType.FOLDING, BikeType.FOLDING.getBaseCost());
    }

    @Test
    void testBikeCreation() {
        assertEquals("BIKE-001", bike.getId());
        assertEquals(BikeType.CLASSIC, bike.getType());
        assertEquals(VehicleState.AVAILABLE, bike.getState());
    }

    @Test
    void testBikeInitialCost() {
        assertEquals(BikeType.CLASSIC.getBaseCost(), bike.getTotalCost());
        assertEquals(BikeType.ELECTRIC.getBaseCost(), electricBike.getTotalCost());
    }

    @Test
    void testAddAccessory() {
        Basket basket = new Basket();
        bike.addAccessory(basket);
        assertEquals(1, bike.getAccessories().size());
        assertEquals(BikeType.CLASSIC.getBaseCost() + 2.0, bike.getTotalCost(), 0.01);
    }

    @Test
    void testMultipleAccessories() {
        bike.addAccessory(new Basket());
        bike.addAccessory(new BaggageRack());
        assertEquals(2, bike.getAccessories().size());
        assertEquals(BikeType.CLASSIC.getBaseCost() + 2.0 + 3.0, bike.getTotalCost(), 0.01);
    }

    @Test
    void testBikeUsageCounter() {
        bike.incrementUsage();
        bike.incrementUsage();
        assertEquals(2, bike.getUsageCounter());
    }

    @Test
    void testBikeMaintenance() {
        for (int i = 0; i < 10; i++) {
            bike.incrementUsage();
        }
        assertTrue(bike.requiresMaintenance());
    }

    @Test
    void testMultipleBikesMaintenanceIndependent() {
        bike.incrementUsage();
        bike.incrementUsage();
        electricBike.incrementUsage();
        
        assertEquals(2, bike.getUsageCounter());
        assertEquals(1, electricBike.getUsageCounter());
        assertFalse(bike.requiresMaintenance());
        assertFalse(electricBike.requiresMaintenance());
    }

    @Test
    void testBikeStateChanges() {
        assertEquals(VehicleState.AVAILABLE, bike.getState());
        bike.setState(VehicleState.BORROWED);
        assertEquals(VehicleState.BORROWED, bike.getState());
        bike.setState(VehicleState.IN_MAINTENANCE);
        assertEquals(VehicleState.IN_MAINTENANCE, bike.getState());
    }
}
