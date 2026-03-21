import java.util.Scanner;

class Student {

    int Roll;
    String Name;
    int DSA_Mark;

    void getdata(){
        Scanner sc = new Scanner(System.in);
        sc.nextLine();
        System.out.print("Enter Roll: ");
        Roll = sc.nextInt();
        sc.nextLine();   // consume newline

        System.out.print("Enter Name: ");
        Name = sc.nextLine();

        System.out.print("Enter DSA Mark: ");
        DSA_Mark = sc.nextInt();
    }

    void showdata() {
        System.out.println("Roll: " + Roll);
        System.out.println("Name: " + Name);
        System.out.println("DSA Mark: " + DSA_Mark);
        System.out.println("------------------------");
    }
}

public class Main9{
    public static void main(String[] args) {

        Student[] s = new Student[5];

        for (int i = 0; i < 5; i++) {
            s[i] = new Student();
            System.out.println("\nEnter details of Student " + (i + 1));
            s[i].getdata();
        }

        // Find highest mark
        int max = s[0].DSA_Mark;
        int index = 0;

        for (int i = 1; i < 5; i++) {
            if (s[i].DSA_Mark > max) {
                max = s[i].DSA_Mark;
                index = i;
            }
        }

        System.out.println("\nStudent with Highest DSA Mark:");
        s[index].showdata();
    }
}