package simulation;

import model.*;
import service.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Main simulation engine for the bike-sharing system.
 */
public class SimulationEngine {
    private final ControlCenter controlCenter;
    private final List<Station> stations;
    private final List<User> users;
    private final Random random;
    private long currentTime;
    private final int timeInterval;
    private final MaintenanceWorker maintenanceWorker;

    public SimulationEngine(int timeInterval) {
        this.controlCenter = ControlCenter.getInstance();
        this.stations = new ArrayList<>();
        this.users = new ArrayList<>();
        this.random = new Random();
        this.currentTime = 0;
        this.timeInterval = timeInterval;
        this.maintenanceWorker = new MaintenanceWorker();
    }

    public void addStation(Station station) {
        stations.add(station);
        controlCenter.registerStation(station);
    }

    public void addVehicle(Vehicle vehicle) {
        controlCenter.registerVehicle(vehicle);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void initializeVehiclesInStations() {
        int vehicleIndex = 0;
        for (Station station : stations) {
            List<Vehicle> vehicles = controlCenter.getAllVehicles();
            while (station.getAvailableSlots() > 0 && vehicleIndex < vehicles.size()) {
                Vehicle vehicle = vehicles.get(vehicleIndex++);
                if (vehicle.getState() == VehicleState.AVAILABLE) {
                    station.addVehicle(vehicle);
                }
            }
        }
    }

    public void run(int durationIntervals) {
        System.out.println("\n================================================");
        System.out.println("DEBUT DE LA SIMULATION");
        System.out.println("Duree: " + (durationIntervals * timeInterval) + " unites de temps");
        System.out.println("================================================\n");

        for (int i = 0; i < durationIntervals; i++) {
            System.out.println("--- INTERVALLE DE TEMPS " + (i + 1) + " ---");
            
            simulateRandomActions();
            controlCenter.simulateTimeInterval();
            checkForMaintenanceNeeded();
            checkForTheftAndDisplay();
            controlCenter.checkAndRedistribute();
            
            printStatus();
            currentTime += timeInterval;
        }

        System.out.println("\n================================================");
        System.out.println("FIN DE LA SIMULATION");
        System.out.println("================================================\n");
        printFinalStatistics();
    }

    private void simulateRandomActions() {
        int actionCount = random.nextInt(3) + 1;
        System.out.println("Nombre d'actions aleatoires: " + actionCount);
        
        for (int i = 0; i < actionCount; i++) {
            if (random.nextBoolean()) {
                simulateVehicleBorrow();
            } else {
                simulateVehicleReturn();
            }
        }
    }

    private void simulateVehicleBorrow() {
        if (stations.isEmpty() || users.isEmpty()) return;

        Station randomStation = stations.get(random.nextInt(stations.size()));
        List<Vehicle> available = randomStation.getAvailableVehicles();

        if (!available.isEmpty()) {
            Vehicle vehicle = available.get(random.nextInt(available.size()));
            User user = users.get(random.nextInt(users.size()));

            if (user.getBorrowedVehicle() == null) {
                double cost = (vehicle instanceof Bike) ? ((Bike) vehicle).getTotalCost() : 5.0;

                if (user.borrowVehicle(vehicle, cost)) {
                    vehicle.setState(VehicleState.BORROWED);
                    randomStation.removeVehicle(vehicle);
                    System.out.println("  EMPRUNT: " + user.getId() + " emprunte " + vehicle.getId() 
                                     + " de " + randomStation.getId() + " (Cout: " 
                                     + String.format("%.2f", cost) + " EUR, Solde: " 
                                     + String.format("%.2f", user.getBalance()) + " EUR)");
                }
            }
        }
    }

    private void simulateVehicleReturn() {
        User userWithBike = users.stream()
            .filter(u -> u.getBorrowedVehicle() != null)
            .findFirst()
            .orElse(null);

        if (userWithBike != null) {
            Vehicle vehicle = userWithBike.getBorrowedVehicle();
            Station randomStation = stations.get(random.nextInt(stations.size()));

            if (randomStation.addVehicle(vehicle)) {
                double cost = (vehicle instanceof Bike) ? ((Bike) vehicle).getTotalCost() : 5.0;
                userWithBike.returnVehicle(cost);
                System.out.println("  RESTITUTION: " + userWithBike.getId() + " restitue " 
                                 + vehicle.getId() + " a " + randomStation.getId() 
                                 + " (Solde restant: " + String.format("%.2f", userWithBike.getBalance()) + " EUR)");
                vehicle.setState(VehicleState.AVAILABLE);
            } else {
                System.out.println("  RESTITUTION ECHEC: " + randomStation.getId() + " est pleine");
            }
        }
    }

    private void checkForMaintenanceNeeded() {
        for (Vehicle vehicle : controlCenter.getAllVehicles()) {
            if (vehicle.requiresMaintenance() && vehicle.getState() == VehicleState.AVAILABLE) {
                maintenanceWorker.work(vehicle);
                System.out.println("  MAINTENANCE DEMARREE: " + vehicle.getId() + " (Usage: " 
                                 + ((Bike)vehicle).getUsageCounter() + "/10)");
            }
            
            if (vehicle.getState() == VehicleState.IN_MAINTENANCE) {
                maintenanceWorker.completeWork(vehicle);
                System.out.println("  MAINTENANCE TERMINEE: " + vehicle.getId());
            }
        }
    }

    private void checkForTheftAndDisplay() {
        int theftCheckCount = random.nextInt(5) + 1; // Random 1-5 vehicles checked for theft
        List<Vehicle> availableVehicles = new ArrayList<>();
        
        for (Station station : stations) {
            for (Vehicle vehicle : station.getVehicles()) {
                if (vehicle.getState() == VehicleState.AVAILABLE) {
                    availableVehicles.add(vehicle);
                }
            }
        }
        
        // Check random vehicles up to theftCheckCount
        for (int i = 0; i < Math.min(theftCheckCount, availableVehicles.size()); i++) {
            Vehicle vehicleToCheck = availableVehicles.get(random.nextInt(availableVehicles.size()));
            availableVehicles.remove(vehicleToCheck);
            
            // Check if vehicle has been unused for 2+ intervals
            if (shouldBeStolen(vehicleToCheck)) {
                vehicleToCheck.setState(VehicleState.STOLEN);
                
                // Remove from station
                for (Station station : stations) {
                    if (station.getVehicles().contains(vehicleToCheck)) {
                        station.removeVehicle(vehicleToCheck);
                        System.out.println("  VOL: " + vehicleToCheck.getId() 
                                         + " vole de la station " + station.getId());
                        break;
                    }
                }
            }
        }
    }

    private boolean shouldBeStolen(Vehicle vehicle) {
        // In a real system, we would check time since last use
        // For now, randomly determine if vehicle is vulnerable to theft (10% chance)
        return random.nextDouble() < 0.10;
    }

    private void printStatus() {
        System.out.println("\nEtat des stations:");
        for (Station station : stations) {
            int occupied = station.getVehicles().size();
            int capacity = station.getCapacity();
            int empty = capacity - occupied;
            System.out.println("  " + station.getId() + ": " + occupied + "/" + capacity 
                             + " places (libres: " + empty + ")");
        }
    }

    private void printFinalStatistics() {
        System.out.println("STATISTIQUES FINALES\n");
        List<Vehicle> allVehicles = controlCenter.getAllVehicles();
        int totalVehicles = allVehicles.size();
        
        int stolenCount = (int) allVehicles.stream()
            .filter(v -> v.getState() == VehicleState.STOLEN).count();
        int inMaintenanceCount = (int) allVehicles.stream()
            .filter(v -> v.getState() == VehicleState.IN_MAINTENANCE).count();
        int borrowedCount = (int) allVehicles.stream()
            .filter(v -> v.getState() == VehicleState.BORROWED).count();
        int availableCount = (int) allVehicles.stream()
            .filter(v -> v.getState() == VehicleState.AVAILABLE).count();

        System.out.println("Nombre total de velos: " + totalVehicles);
        System.out.println("  - Disponibles: " + availableCount);
        System.out.println("  - Empruntes: " + borrowedCount);
        System.out.println("  - En maintenance: " + inMaintenanceCount);
        System.out.println("  - VOLES: " + stolenCount);
        
        if (stolenCount > 0) {
            System.out.println("\nVelos voles:");
            for (Vehicle v : allVehicles) {
                if (v.getState() == VehicleState.STOLEN) {
                    System.out.println("  - " + v.getId());
                }
            }
        }
        
        System.out.println("\nUtilisateurs:");
        double totalBalance = 0;
        for (User user : users) {
            double balance = user.getBalance();
            System.out.println("  " + user.getId() + ": " + String.format("%.2f", balance) + " EUR");
        }
    }
}
