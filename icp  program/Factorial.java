import java.util.Scanner;
class Factorial
{
    public static void main (String args[])
    {
        Scanner sc=new Scanner(System.in);
        int no=5;
        in t f=1; 
        while(no>0)
        {
	        f=f*no;
	        no=no-1;
        }
        System.out.println("factorial="+f);
    }
}