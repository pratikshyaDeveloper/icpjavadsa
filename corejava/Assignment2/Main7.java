import java.util.Scanner;
interface Flyable {
    void fly();
}
interface Swimmable {
    void swim();
}
class Duck implements Flyable, Swimmable {

    String name;

    Duck(String name) {
        this.name = name;
    }

    // Implement fly method
    public void fly() {
        System.out.println(name + " is Flying.");
    }

    // Implement swim method
    public void swim() {
        System.out.println(name + " is Swimming.");
    }

    // Display method
    void displayDetails() {
        System.out.println("Duck Name: " + name);
        System.out.println("Can Fly and Swim.");
    }
}
public class Main7{
    public static void main(String[] args) {

        Duck d1 = new Duck("Donald");

        d1.fly();
        d1.swim();
        d1.displayDetails();
    }
}