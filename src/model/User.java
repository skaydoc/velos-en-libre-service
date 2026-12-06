package model;
/**
 * Represents a user of the bike-sharing system.
 */
public class User {
    private final String id;
    private double balance;
    private Vehicle borrowedVehicle;
    private long borrowStartTime;

    public User(String id, double initialBalance) {
        this.id = id;
        this.balance = initialBalance;
        this.borrowedVehicle = null;
        this.borrowStartTime = 0;
    }

    public String getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public Vehicle getBorrowedVehicle() {
        return borrowedVehicle;
    }

    public boolean canAfford(double cost) {
        return balance >= cost;
    }

    public boolean borrowVehicle(Vehicle vehicle, double cost) {
        if (borrowedVehicle != null) {
            return false;
        }
        if (!canAfford(cost)) {
            return false;
        }
        borrowedVehicle = vehicle;
        borrowStartTime = System.currentTimeMillis();
        return true;
    }

    public void returnVehicle(double cost) {
        if (borrowedVehicle != null) {
            balance -= cost;
            borrowedVehicle.incrementUsage();
            borrowedVehicle = null;
            borrowStartTime = 0;
        }
    }

    public void addBalance(double amount) {
        this.balance += amount;
    }

    @Override
    public String toString() {
        return "User{" + "id='" + id + '\'' + ", balance=" + balance 
               + ", borrowed=" + (borrowedVehicle != null) + '}';
    }
}
