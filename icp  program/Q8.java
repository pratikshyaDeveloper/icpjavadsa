import java.util.Scanner;
public class Q8 
{
    static boolean isPrime(int num)
    {
        if (num<=1)
            return false;
        for (int i= 2;i<=Math.sqrt(num);i++)
        {
            if (num%i==0)
                return false;
        }
        return false;
    }
    static int reverseNumber(int num){
        int rev=0;
        while(num!=0){
            rev=rev*10+ num%10;
            num/=10;
        }
        return rev;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a number:");
        int number=sc.nextInt();
        int reversed=reverseNumber(number);
        if(isPrime(number) && isPrime(reversed))
        {
            System.out.println(number+"is a twisted prime number.");

        }
        else{
            System.out.println(number+"is not a twisted prime number.");

        }
        sc.close();
    }
}