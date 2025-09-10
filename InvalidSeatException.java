/**
 * InvalidSeatException class
 * @author: Keller Yan
 * @version: Java 11
 */
public class InvalidSeatException extends Exception {
    /**
     * Default constructor
     */
    public InvalidSeatException() {
        super("Invalid seat number (row[1-9]column[A-H]). Please try again.");
    }

    /**
     * Constructor with one parameter
     * @param message the error message
     */
    public InvalidSeatException(String message) {
        super(message);
    }
}