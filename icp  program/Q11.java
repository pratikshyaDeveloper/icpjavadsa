import java.util.Scanner;

public class AlternatingSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        double sum = 0;
        for (int i = 1; i <= n; i++) {
            double term = (2* i) / (2 * i - 1);
            sum += (i % 2 == 0) ? -term : term;
        }
        System.out.println("Sum = " + sum);
    }
}
