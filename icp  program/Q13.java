import java.util. Scanner;
public class A5Q2{
	public static void main (String args[]) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter first number");
        int num1= sc.nextInt();
        System.out.println("Enter second number" );                                                              
	    int num2 = sc.nextInt();
	    int sum1 = 0,sum2 = 0;
	    for(int i=1;i<num1;i++)
	    {
	    	if(num1%i==0)
	    		sum1 += i;
	    }
	    for(int i=1;i<num2;i++)
	    {
	    	if(num2%i==0)
	    		sum2 += i;
	    }
	    if(num1==sum2 && num2==sum1)
	    	System.out.println(num1+","+num2+"are amicable number.");
	    else
	    	System.out.println("they are not amicable number.");
	    sc.close();
	}
}

	