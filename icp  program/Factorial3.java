//solve these using method(Return value with arguement)
import java.util.Scanner;
class Factorial
{
    public static int facttest(int no)
    {
        
        int f=1;
        while(no>0)
        {
            f=f*no;
            no=no-1;
        }
        return f;
    }
    public static void main (String args[])
    {
        
        int s;
        s=facttest(3)+facttest(4)+facttest(5);
        System.out.println("sum fact="+s);
    }
}