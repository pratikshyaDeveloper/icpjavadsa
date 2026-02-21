import java.util.Scanner;
class A3Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the age of the person: ");
        int age = sc.nextInt();

        if (age >= 18)
            System.out.println("You are eligible to  vote");
        else
            System.out.println("you are not eligible to vote");
    }
}
