package model;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bike that can be borrowed from the bike-sharing system.
 */
public class Bike extends Vehicle {
    private final BikeType type;
    private final List<Accessory> accessories;

    public Bike(String id, BikeType type, double baseCost) {
        super(id, baseCost);
        this.type = type;
        this.accessories = new ArrayList<>();
    }

    public BikeType getType() {
        return type;
    }

    public List<Accessory> getAccessories() {
        return new ArrayList<>(accessories);
    }

    public void addAccessory(Accessory accessory) {
        this.accessories.add(accessory);
    }

    public double getTotalCost() {
        double total = costPerHour;
        for (Accessory accessory : accessories) {
            total += accessory.getAdditionalCost();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Bike{" + "id='" + id + '\'' + ", type=" + type + ", accessories=" 
               + accessories.size() + ", state=" + state + '}';
    }
}
