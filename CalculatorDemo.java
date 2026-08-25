package section2;

/**
 * Section 2 - Question 4
 * Uses lambda expressions to implement Calculator for +, -, and *.
 */
public class CalculatorDemo {
    public static void main(String[] args) {
        Calculator addition = (a, b) -> a + b;
        Calculator subtraction = (a, b) -> a - b;
        Calculator multiplication = (a, b) -> a * b;

        int x = 12;
        int y = 5;

        System.out.println("Addition: " + addition.compute(x, y));
        System.out.println("Subtraction: " + subtraction.compute(x, y));
        System.out.println("Multiplication: " + multiplication.compute(x, y));
    }
}
