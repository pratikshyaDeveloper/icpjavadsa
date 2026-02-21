import java.util.Scanner;
class Ifelse1
{
	public static void main(String args[])
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int no=sc.nextInt();
	if(no>0)
	{
		System.out.println("number is a positive number");
	}
    else
	{
		System.out.println("number is a negative number");
	}
}

}