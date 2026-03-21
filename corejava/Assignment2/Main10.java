import java.util.Scanner;
class Person {

    String name;
    int age;

    // Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Employee extends Person {

    int Eid;
    double salary;

    // Constructor using super
    Employee(String name, int age, int Eid, double salary) {
        super(name, age);   // call Person constructor
        this.Eid = Eid;
        this.salary = salary;
    }

    void empDisplay() {
        super.displayPerson();   // display base class data
        System.out.println("Employee ID: " + Eid);
        System.out.println("Salary: " + salary);
    }
}
public class Main10{
    public static void main(String[] args) {

        Employee e1 = new Employee("Ankit Sharma", 30, 101, 50000);

        e1.empDisplay();
    }
}