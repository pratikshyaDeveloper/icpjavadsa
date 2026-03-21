import java.util.Scanner;
class Distance {

    int feet;
    int inches;

    // Constructor
    Distance(int feet, int inches) {
        this.feet = feet;
        this.inches = inches;
    }

    void displayDistance() {
        System.out.println("Distance: " + feet + "' " + inches + "\"");
    }
}
class Measurement extends Distance {

    double centimetres;

    // Constructor using super
    Measurement(int feet, int inches, double centimetres) {
        super(feet, inches);   // Call base class constructor
        this.centimetres = centimetres;
    }

    void displayMeasurement() {
        super.displayDistance();   // Display feet & inches
        System.out.println("Distance in Centimetres: " + centimetres);
    }
}
public class Main12{
    public static void main(String[] args) {

        Measurement m1 = new Measurement(5, 8, 172.72);

        m1.displayMeasurement();
    }
}