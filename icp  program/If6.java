import java.util.Scanner;
class If6{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int no = sc.nextInt();
		if(no<=0)
		{
			System.out.println("-ve number");
		}
		if(no>=0){
			System.out.println("+ve number");
        }
        if(no%2==0)
        {
        	System.out.println("number is even");
        }
        if(no%2!=0)
        {
        	System.out.println("number is odd");
        }
	}
}