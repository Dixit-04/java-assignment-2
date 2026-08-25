package section1;

import utilities.MathUtils;

/**
 * Section 1 - Question 1
 * Demonstrates importing and using a class from a custom package.
 */
public class PackageDemo {
    public static void main(String[] args) {
        MathUtils mathUtils = new MathUtils();
        int result = mathUtils.add(15, 27);
        System.out.println("Sum of 15 and 27 = " + result);
    }
}
