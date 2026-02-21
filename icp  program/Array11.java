import java.util.Scanner;
class Array11
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many element store in array");
		int size=sc.nextInt();
		int arr[]=new int[size];
		int s=0;
		int i;
		System.out.println("enter"+size+"elements");
		//keyboard input
		for(i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		//display
		System.out.println("elements are");
		for(i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]+"\t");
		}
		//sum of element
		for(i=0;i<arr.length;i++)
		{
			s=s+arr[i];
		}
		System.out.println("\nsum="+s);
		System.out.println("average="+s/arr.length); 
	}
}