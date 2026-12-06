package service;

import model.*;
import java.util.List;

/**
 * Interface defining the strategy for redistributing vehicles across stations.
 */
public interface RedistributionStrategy {
    void redistribute(List<Station> stations, List<Vehicle> availableVehicles);
}
