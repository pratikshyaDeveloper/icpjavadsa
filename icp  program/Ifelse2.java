import java.util.Scanner;
class Ifelse2
{
	public static void main(String args[])
	{
	Scanner sc=new Scanner (System.in);
    System.out.println("Enter a number");
	int no=sc.nextInt();
	if(no%2==0)
    {
        System.out.println("number is a even number");
	}
	else
	{
		System.out.println("number is a odd number");
	}
   }
	
}