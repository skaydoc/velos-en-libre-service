package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the User class.
 */
public class UserTest {
    private User user1;
    private User user2;
    private User user3;
    private Bike bike1;
    private Bike bike2;

    @BeforeEach
    void setUp() {
        user1 = new User("USER-001", 100.0);
        user2 = new User("USER-002", 50.0);
        user3 = new User("USER-003", 200.0);
        bike1 = new Bike("BIKE-001", BikeType.CLASSIC, BikeType.CLASSIC.getBaseCost());
        bike2 = new Bike("BIKE-002", BikeType.ELECTRIC, BikeType.ELECTRIC.getBaseCost());
    }

    @Test
    void testUserCreation() {
        assertEquals("USER-001", user1.getId());
        assertEquals(100.0, user1.getBalance());
        assertNull(user1.getBorrowedVehicle());
    }

    @Test
    void testMultipleUsersCreation() {
        assertEquals(100.0, user1.getBalance());
        assertEquals(50.0, user2.getBalance());
        assertEquals(200.0, user3.getBalance());
    }

    @Test
    void testCanAfford() {
        assertTrue(user1.canAfford(50.0));
        assertFalse(user1.canAfford(150.0));
        assertTrue(user3.canAfford(200.0));
    }

    @Test
    void testBorrowVehicle() {
        double cost = bike1.getTotalCost();
        assertTrue(user1.borrowVehicle(bike1, cost));
        assertEquals(bike1, user1.getBorrowedVehicle());
    }

    @Test
    void testBorrowMultipleUsers() {
        double cost1 = bike1.getTotalCost();
        double cost2 = bike2.getTotalCost();
        
        assertTrue(user1.borrowVehicle(bike1, cost1));
        assertTrue(user2.borrowVehicle(bike2, cost2));
        
        assertEquals(bike1, user1.getBorrowedVehicle());
        assertEquals(bike2, user2.getBorrowedVehicle());
    }

    @Test
    void testBorrowWithInsufficientFunds() {
        double cost = 150.0;
        assertFalse(user1.borrowVehicle(bike1, cost));
        assertNull(user1.getBorrowedVehicle());
    }

    @Test
    void testReturnVehicle() {
        double cost = bike1.getTotalCost();
        user1.borrowVehicle(bike1, cost);
        user1.returnVehicle(cost);
        
        assertNull(user1.getBorrowedVehicle());
        assertEquals(100.0 - cost, user1.getBalance(), 0.01);
        assertEquals(1, bike1.getUsageCounter());
    }

    @Test
    void testCannotBorrowTwice() {
        user1.borrowVehicle(bike1, 5.0);
        assertFalse(user1.borrowVehicle(bike2, 10.0));
    }
}
