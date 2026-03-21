import java.util.Scanner;
class Employee {

    String name;
    double salary;

    // Constructor
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void displayEmployeeInfo() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
class Manager extends Employee {

    String department;

    // Constructor using super
    Manager(String name, double salary, String department) {
        super(name, salary);   // Call base class constructor
        this.department = department;
    }

    void displayManagerDetails() {
        super.displayEmployeeInfo();   // Call base class method
        System.out.println("Department: " + department);
    }
}
public class Main8{
    public static void main(String[] args) {

        Manager m1 = new Manager("Ravi Kumar", 75000, "IT");

        m1.displayManagerDetails();
    }
}