import java.util.Scanner;
class Method2
{
	static void check()
	{
		  Scanner sc=new Scanner(System.in);
		int n; 
		System.out.println("enter no ");
		n=sc.nextInt();
		if(n%2==0)
           System.out.println("even number");
		else
			System.out.println("odd number");
	}
	public static void main(String arg[])
	{
		
            check();
    }
}
