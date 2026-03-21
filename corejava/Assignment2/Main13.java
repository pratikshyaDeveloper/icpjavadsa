import java.util.Scanner;
class PointType {

    protected double x;
    protected double y;

    // Default Constructor
    PointType() {
        x = 0;
        y = 0;
    }

    // Parameterized Constructor
    PointType(double x, double y) {
        this.x = x;
        this.y = y;
    }

    void setPoint(double x, double y) {
        this.x = x;
        this.y = y;
    }

    void printPoint() {
        System.out.println("Center Point: (" + x + ", " + y + ")");
    }

    double getX() {
        return x;
    }

    double getY() {
        return y;
    }
}
class CircleType extends PointType {

    private double radius;

    // Constructor
    CircleType(double x, double y, double radius) {
        super(x, y);   // Call PointType constructor
        this.radius = radius;
    }

    void setRadius(double radius) {
        this.radius = radius;
    }

    void printRadius() {
        System.out.println("Radius: " + radius);
    }

    double area() {
        return 3.14 * radius * radius;
    }

    double circumference() {
        return 2 * 3.14 * radius;
    }

    void displayCircle() {
        printPoint();      // From parent class
        printRadius();
        System.out.println("Area: " + area());
        System.out.println("Circumference: " + circumference());
    }
}
public class Main13{
    public static void main(String[] args) {

        CircleType c1 = new CircleType(3, 4, 5);

        c1.displayCircle();
    }
}