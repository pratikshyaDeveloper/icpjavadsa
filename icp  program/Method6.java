import java.util.*;
class Method6
{
    static int check(int n)
    {
        if(n % 2 == 0)
            return 1;   // even
        else
            return 0;   // odd
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n, result;
        System.out.println("Enter a number:");
        n = sc.nextInt();
        result = check(n);

        if(result == 1)
            System.out.println("Even number");
        else
            System.out.println("Odd number");
    }
}