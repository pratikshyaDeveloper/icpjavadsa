import java.util.Scanner;
class If7
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int no=sc.nextInt();
		if(no<9)
		{
			if(no<100){
				System.out.println("2 digit number");
			}

		}
	}
}