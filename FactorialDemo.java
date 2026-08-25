package section3;

/**
 * Section 3 - Question 10
 * Demonstrates throw and throws by calculating a factorial and throwing
 * an exception if the input number is negative.
 */
public class FactorialDemo {

    public static long factorial(int n) throws IllegalArgumentException {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers: " + n);
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] inputs = {5, -3};

        for (int n : inputs) {
            try {
                System.out.println("Factorial of " + n + " = " + factorial(n));
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
