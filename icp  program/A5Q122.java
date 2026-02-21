import java.util.Scanner;
class A5Q111
{
	public static void main(String args[])
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the first number:");
		int no1=sc.nextInt();
		System.out.println("Enter the second number:");
		int no2=sc.nextInt();
		for(;no1<=no2;no1++){
			int f=1;
			for(int i=1;i<=no1 ;i++){
				f=f*i;
			}
			System.out.println("factorial of"+no1+"is:"+f);
		}
	}
}