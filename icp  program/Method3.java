import java.util.Scanner;
class Method3
{
	static void sical()
	{
		  Scanner sc=new Scanner(System.in);
		  float p, r, t, si;

        System.out.println("Enter principal, rate and time:");
        p = sc.nextFloat();
        r = sc.nextFloat();
        t = sc.nextFloat();

        si = (p * r * t) / 100;
        System.out.println("Simple Interest = " + si);
    }

    public static void main(String args[])
    {
        
        sical();
     }
}
