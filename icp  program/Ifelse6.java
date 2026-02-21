import java.util.Scanner;
class Ifelse6
{
	public static void main(String args[]);
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number ");
        int no=sc.nextInt();
        String msg;
        msg=no%2==0?"even no":"odd no";
        System.out.println(msg);
	}
}
