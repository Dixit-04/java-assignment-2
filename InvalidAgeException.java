package section3;

/**
 * Section 3 - Questions 8 and 9
 * Custom checked exception thrown when a user's age is less than 18.
 */
public class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}
