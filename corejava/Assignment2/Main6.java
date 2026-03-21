import java.util.Scanner;
class Shape {

    String color;

    Shape(String c) {
        color = c;
    }
}
class Circle extends Shape {

    double radius;

    Circle(String c, double r) {
        super(c);     // Call base class constructor
        radius = r;
    }

    double area() {
        return 3.14 * radius * radius;
    }

    void display() {
        System.out.println("Shape: Circle");
        System.out.println("Color: " + color);
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + area());
        System.out.println("-----------------------");
    }
}
class Rectangle extends Shape {

    double length, width;

    Rectangle(String c, double l, double w) {
        super(c);   // Call base class constructor
        length = l;
        width = w;
    }

    double area() {
        return length * width;
    }

    void display() {
        System.out.println("Shape: Rectangle");
        System.out.println("Color: " + color);
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + area());
        System.out.println("-----------------------");
    }
}
public class Main6{
    public static void main(String[] args) {

        Circle c1 = new Circle("Red", 5);
        Rectangle r1 = new Rectangle("Blue", 4, 6);

        c1.display();
        r1.display();
    }
}