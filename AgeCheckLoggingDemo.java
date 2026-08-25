package section3;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Section 3 - Question 9
 * Handles the custom InvalidAgeException and logs the error to a file
 * using java.util.logging.
 */
public class AgeCheckLoggingDemo {

    private static final Logger logger = Logger.getLogger(AgeCheckLoggingDemo.class.getName());

    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be at least 18. Provided age: " + age);
        }
        System.out.println("Age " + age + " is valid.");
    }

    public static void main(String[] args) {
        try {
            FileHandler fileHandler = new FileHandler("age-check.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
        } catch (IOException e) {
            System.out.println("Could not set up log file: " + e.getMessage());
        }

        try {
            validateAge(16);
        } catch (InvalidAgeException e) {
            logger.log(Level.SEVERE, "Invalid age encountered", e);
            System.out.println("Exception logged to age-check.log: " + e.getMessage());
        }
    }
}
