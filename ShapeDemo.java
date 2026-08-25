package section1;

import shapes.Circle;
import shapes.Rectangle;
import shapes.Shape;

/**
 * Section 1 - Question 2
 * Demonstrates the Shape interface implemented by Circle and Rectangle.
 */
public class ShapeDemo {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);

        System.out.printf("Circle -> area: %.2f, perimeter: %.2f%n", circle.area(), circle.perimeter());
        System.out.printf("Rectangle -> area: %.2f, perimeter: %.2f%n", rectangle.area(), rectangle.perimeter());
    }
}
