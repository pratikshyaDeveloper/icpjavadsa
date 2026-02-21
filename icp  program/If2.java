import java.util.Scanner;
class If2{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int no = sc.nextInt();
		if(no<0)
		{
			System.out.println("-ve number");
		}
	}
}