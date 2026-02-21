import java.util.Scanner;
class Method8
{
	static String check()
	{
		Scanner sc= new Scanner(System.in);
		int no;
		System.out.println("Enter a number");
		no=sc.nextInt();
		if(no%2==0)
			return("even number");
		else
			return(" odd number");

	}
	public static void main (String args[])
	{
		String msg=check();
		System.out.println(msg);
	}
}