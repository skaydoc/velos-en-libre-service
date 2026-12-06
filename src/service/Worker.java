package service;

import model.*;

/**
 * Interface defining a worker who can perform operations on vehicles.
 */
public interface Worker {
    void work(Vehicle vehicle);
    int getWorkDuration();
}
