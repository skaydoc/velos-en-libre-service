package service;
import model.*;

/**
 * Worker responsible for vehicle maintenance.
 */
public class MaintenanceWorker implements Worker {
    private static final int WORK_DURATION = 2;

    @Override
    public void work(Vehicle vehicle) {
        vehicle.setState(VehicleState.IN_MAINTENANCE);
    }

    @Override
    public int getWorkDuration() {
        return WORK_DURATION;
    }

    public void completeWork(Vehicle vehicle) {
        vehicle.setState(VehicleState.AVAILABLE);
        vehicle.resetUsageCounter();
    }
}
