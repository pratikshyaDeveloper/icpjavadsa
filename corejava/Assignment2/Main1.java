import java.util.Scanner;

class Complex{
    double real;
    double imag;

    // Method to set data
    void setData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Real Part: ");
        real = sc.nextDouble();
        System.out.print("Enter Imaginary Part: ");
        imag = sc.nextDouble();
    }

    // Method to display complex number
    void display() {
        System.out.println(real + " + " + imag + "i");
    }

    // Method to add two complex numbers
    public Complex add(Complex c1, Complex c2) {
        Complex result = new Complex();
        result.real = c1.real + c2.real;
        result.imag = c1.imag + c2.imag;
        return result;
    }
}
public class Main1{
    public static void main(String[] args) {

        Complex c1 = new Complex();
        Complex c2 = new Complex();
        Complex result;

        System.out.println("Enter First Complex Number:");
        c1.setData();

        System.out.println("\nEnter Second Complex Number:");
        c2.setData();

        result = c1.add(c1, c2);

        System.out.println("\nFirst Complex Number:");
        c1.display();

        System.out.println("Second Complex Number:");
        c2.display();

        System.out.println("Sum of Complex Numbers:");
        result.display();
    }
}