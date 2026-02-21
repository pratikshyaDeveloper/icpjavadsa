 import java.util.Scanner;
 public class Q14
 {
 	public static void main (String args[])
 	{
 		Scanner sc=new Scanner(System.in);
 		System.out.print("Enter the number:");
 		int num=sc.nextInt();
 		int temp=num;
 		int sum=0;
 		while(num>0){
 			int f=1;
 			int d=num%10;
 			for(int i=d;i>=1;i--)
 			{
 				f=f*i;
 			}
 			sum=sum+f;
 			num=num/10;

 		}
 		if(temp==sum)
 			System.out.println(temp+"is a strong number");
        else
        	System.out.println(temp+"is not a strong number");
        sc.close();

 	}

 }