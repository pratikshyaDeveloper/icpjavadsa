import java.util.Scanner;
class Vehicle {

    String model;
    int year;

    // Constructor
    Vehicle(String m, int y) {
        model = m;
        year = y;
    }

    void displayVehicle() {
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}
class Car extends Vehicle {

    int carId;
    double price;

    // Constructor using super
    Car(String m, int y, int id, double p) {
        super(m, y);   // Calling base class constructor
        carId = id;
        price = p;
    }

    void carDisplay() {
        super.displayVehicle();  // Display base class details
        System.out.println("Car ID: " + carId);
        System.out.println("Price: " + price);
    }
}
public class Main5{
    public static void main(String[] args) {

        Car c1 = new Car("Honda City", 2023, 101, 1200000);

        c1.carDisplay();
    }
}