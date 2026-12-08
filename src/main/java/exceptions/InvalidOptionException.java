
package exceptions;

/**
 * Custom checked exception thrown when an invalid menu choice is submitted.
 *
 * @author Rohit Shrestha
 */
public class InvalidOptionException extends Exception {

    /**
     * Default no-argument constructor.
     */
    public InvalidOptionException() {
        super();
    }

    /**
     * Constructs an exception with an error message.
     *
     * @param message the detail message
     */
    public InvalidOptionException(String message) {
        super(message);
    }

    /**
     * Constructs an exception with a message and a nested cause.
     *
     * @param message the detail message
     * @param cause the underlying cause
     */
    public InvalidOptionException(String message, Throwable cause) {
        super(message, cause);
    }
}
