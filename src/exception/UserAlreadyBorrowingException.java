package exception;

/**
 * Exception thrown when a user tries to borrow while already borrowing a vehicle.
 */
public class UserAlreadyBorrowingException extends BikeException {
    public UserAlreadyBorrowingException(String userId) {
        super("User " + userId + " is already borrowing a vehicle");
    }
}
