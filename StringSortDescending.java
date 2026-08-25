package section2;

import java.util.ArrayList;
import java.util.List;

/**
 * Section 2 - Question 5
 * Sorts a list of strings in descending order using a lambda expression.
 */
public class StringSortDescending {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Banana", "Apple", "Mango", "Cherry", "Date"));

        names.sort((a, b) -> b.compareTo(a));
        // Equivalent built-in option: names.sort(java.util.Collections.reverseOrder());

        System.out.println("Strings sorted in descending order:");
        names.forEach(System.out::println);
    }
}
