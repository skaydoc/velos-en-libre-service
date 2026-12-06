package exception;

/**
 * Exception thrown when a station is at full capacity.
 */
public class StationFullException extends BikeException {
    public StationFullException(String stationId) {
        super("Station " + stationId + " is at full capacity");
    }
}
