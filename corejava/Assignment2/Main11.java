import java.util.Scanner;

class Bank {

    String bankName;
    double depositAmount;
    static double totalAmount = 0;

    void setBankName(String name) {
        bankName = name;
    }

    void setAmount(double amount) {
        if (amount >= 1000) {
            depositAmount = amount;
            totalAmount += amount;
        } else {
            System.out.println("Minimum deposit should be 1000. Setting to 1000.");
            depositAmount = 1000;
            totalAmount += 1000;
        }
    }

    void showData() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Deposit Amount: " + depositAmount);
        System.out.println("---------------------------");
    }
}

public class Main11{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank[] b = new Bank[5];

        for (int i = 0; i < 5; i++) {
            b[i] = new Bank();

            System.out.println("\nEnter details for Bank " + (i + 1));

            System.out.print("Enter Bank Name: ");
            String name = sc.nextLine();
            b[i].setBankName(name);

            System.out.print("Enter Deposit Amount: ");
            double amount = sc.nextDouble();
            sc.nextLine(); // consume newline
            b[i].setAmount(amount);
        }

        System.out.println("\n--- Bank Details ---");
        for (int i = 0; i < 5; i++) {
            b[i].showData();
        }

        // Find minimum deposit bank
        double min = b[0].depositAmount;
        int index = 0;

        for (int i = 1; i < 5; i++) {
            if (b[i].depositAmount < min) {
                min = b[i].depositAmount;
                index = i;
            }
        }

        System.out.println("Total Amount Deposited in All Banks: " + Bank.totalAmount);
        System.out.println("Bank with Minimum Deposit: " + b[index].bankName);
    }
}