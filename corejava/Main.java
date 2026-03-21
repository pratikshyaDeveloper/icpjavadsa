import java.util.Scanner;
class Car {
    String model;
    int year;
    void setDetails(String m, int y) {
        model = m;
        year = y;
    }

    void displayDetails() {
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // First object
        Car car1 = new Car();
        car1.model = "Toyota";
        car1.year = 2020;
        
        // Second Object
        Car car2 = new Car();
        System.out.println("Enter Model:");
        String m = sc.nextLine();
        System.out.println("Enter Year:");
        int y = sc.nextInt();
        car2.setDetails(m, y);

        // Display Details
        System.out.println("\nCar 1 Details:");
        car1.displayDetails();

        System.out.println("\nCar 2 Details:");
        car2.displayDetails();

        // Check Newer Car
        if (car1.year > car2.year) {
            System.out.println("\nCar 1 is newer.");
        } else if (car2.year > car1.year) {
            System.out.println("\nCar 2 is newer.");
        } else {
            System.out.println("\nBoth cars are of same year.");
        }
    }
}