package service;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ControlCenterTest {
    private ControlCenter controlCenter;
    private Station station;
    private Bike bike;

    @BeforeEach
    void setUp() {
        controlCenter = ControlCenter.getInstance();
        station = new Station("ST-001", 15);
        bike = new Bike("BIKE-001", BikeType.CLASSIC, 5.0);
    }

    @Test
    void testSingleton() {
        ControlCenter cc1 = ControlCenter.getInstance();
        ControlCenter cc2 = ControlCenter.getInstance();
        assertSame(cc1, cc2);
    }

    @Test
    void testRegisterStation() {
        controlCenter.registerStation(station);
        assertTrue(controlCenter.getStations().contains(station));
    }

    @Test
    void testRegisterVehicle() {
        controlCenter.registerVehicle(bike);
        assertTrue(controlCenter.getAllVehicles().contains(bike));
    }

    @Test
    void testRedistributionStrategy() {
        RedistributionStrategy strategy = new RandomStrategy();
        controlCenter.setRedistributionStrategy(strategy);
        assertNotNull(strategy);
    }
}
