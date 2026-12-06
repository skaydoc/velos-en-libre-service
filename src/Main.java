import model.*;
import simulation.*;

/**
 * Entry point for the bike-sharing simulation.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("================================================");
        System.out.println("SIMULATION - LOCATION DE VELOS EN LIBRE SERVICE");
        System.out.println("================================================\n");
        
        SimulationEngine engine = new SimulationEngine(1);

        // Create stations
        Station station1 = new Station("ST-001", 15);
        Station station2 = new Station("ST-002", 12);
        engine.addStation(station1);
        engine.addStation(station2);
        System.out.println("Stations creees: ST-001 (15 places), ST-002 (12 places)");

        System.out.println("\nVelos crees:");
        for (int i = 1; i <= 5; i++) {
            Bike bike = new Bike("BIKE-" + String.format("%03d", i), BikeType.CLASSIC, BikeType.CLASSIC.getBaseCost());
            engine.addVehicle(bike);
            System.out.println("  - BIKE-" + String.format("%03d", i) + ": Classique (5.00 EUR)");
        }
        
        for (int i = 6; i <= 7; i++) {
            Bike bike = new Bike("BIKE-" + String.format("%03d", i), BikeType.ELECTRIC, BikeType.ELECTRIC.getBaseCost());
            bike.addAccessory(new Basket());
            engine.addVehicle(bike);
            System.out.println("  - BIKE-" + String.format("%03d", i) + ": Electrique + Panier (12.00 EUR)");
        }
        
        for (int i = 8; i <= 8; i++) {
            Bike bike = new Bike("BIKE-" + String.format("%03d", i), BikeType.FOLDING, BikeType.FOLDING.getBaseCost());
            bike.addAccessory(new BaggageRack());
            engine.addVehicle(bike);
            System.out.println("  - BIKE-" + String.format("%03d", i) + ": Pliant + Porte-bagages (11.00 EUR)");
        }

        System.out.println("\nUtilisateurs crees:");
        for (int i = 1; i <= 8; i++) {
            double balance = 50.0 + (i * 25.0);
            User user = new User("USER-" + String.format("%03d", i), balance);
            engine.addUser(user);
            System.out.println("  - USER-" + String.format("%03d", i) + ": " + balance + " EUR");
        }

        // Initialize and run
        System.out.println("\n================================================");
        engine.initializeVehiclesInStations();
        engine.run(10);
    }
}
