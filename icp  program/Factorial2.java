//long program
import java.util.Scanner;
class Factorial
{
    public static void main (String args[])
    {
        Scanner sc=new Scanner(System.in);
        int no=5;
        int f=1; 
        int s=0;
        while(no>0)
        {
	        f=f*no;
	        no=no-1;
        }
        s=s+f;
        no=4;
        f=1;
        while(no>0){
            f=f*no;
            no=no-1;
        }
        s=s+f;
        System.out.println("sum factorial="+s);
    }
}