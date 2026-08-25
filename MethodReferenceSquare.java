package section2;

import java.util.function.Function;

/**
 * Section 2 - Question 6
 * Uses a method reference to a static method to compute the square of a number.
 */
public class MethodReferenceSquare {

    public static int square(int number) {
        return number * number;
    }

    public static void main(String[] args) {
        Function<Integer, Integer> squareFunction = MethodReferenceSquare::square;

        int value = 9;
        System.out.println("Square of " + value + " = " + squareFunction.apply(value));
    }
}
