import java.util.Scanner;
abstract class Shape {
    abstract void area();
}
class Square extends Shape {

    double side;

    Square(double s) {
        side = s;
    }

    void area() {
        double ar = side * side;
        System.out.println("Area of Square: " + ar);
    }
}
class Triangle extends Shape {

    double base, height;

    Triangle(double b, double h) {
        base = b;
        height = h;
    }

    void area() {
        double ar = 0.5 * base * height;
        System.out.println("Area of Triangle: " + ar);
    }
}
class Circle extends Shape {

    double radius;

    Circle(double r) {
        radius = r;
    }

    void area() {
        double ar = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + ar);
    }
}
public class Main4{
    public static void main(String[] args) {

        Shape s1 = new Square(5);
        Shape s2 = new Triangle(4, 6);
        Shape s3 = new Circle(3);

        s1.area();
        s2.area();
        s3.area();
    }
}