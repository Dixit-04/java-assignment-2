package section3;

/**
 * Section 3 - Question 7
 * Demonstrates the difference between try-catch and try-catch-finally
 * while dividing two numbers and handling ArithmeticException.
 */
public class TryCatchFinallyDemo {

    public static void divideWithTryCatch(int a, int b) {
        try {
            int result = a / b;
            System.out.println("try-catch result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("try-catch caught: " + e.getMessage());
        }
    }

    public static void divideWithTryCatchFinally(int a, int b) {
        try {
            int result = a / b;
            System.out.println("try-catch-finally result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("try-catch-finally caught: " + e.getMessage());
        } finally {
            // The finally block always executes, whether or not an exception occurred.
            System.out.println("finally block executed - cleanup code runs here.");
        }
    }

    public static void main(String[] args) {
        System.out.println("Demonstrating try-catch:");
        divideWithTryCatch(10, 0);

        System.out.println();

        System.out.println("Demonstrating try-catch-finally:");
        divideWithTryCatchFinally(10, 0);
    }
}
