package section1;

import java.util.ArrayList;

/**
 * Section 1 - Question 3
 * Imports ArrayList from java.util to store and display integers.
 */
public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(25);
        numbers.add(37);
        numbers.add(42);

        System.out.println("List of integers:");
        for (int number : numbers) {
            System.out.println(number);
        }
    }
}
