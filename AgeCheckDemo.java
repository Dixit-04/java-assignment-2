package section3;

/**
 * Section 3 - Question 8
 * Demonstrates throwing and catching the custom InvalidAgeException.
 */
public class AgeCheckDemo {

    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be at least 18. Provided age: " + age);
        }
        System.out.println("Age " + age + " is valid.");
    }

    public static void main(String[] args) {
        int[] ages = {15, 21};

        for (int age : ages) {
            try {
                validateAge(age);
            } catch (InvalidAgeException e) {
                System.out.println("Caught exception: " + e.getMessage());
            }
        }
    }
}
