import java .util.Scanner;
class Switch1{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		int no1,no2,ch;
		System.out.println("Enter two numbers");
		no1=sc.nextInt();
		no2=sc.nextInt();
		System.out.println("Enter your choice\n1.add\n2.sub\n3.mult\n");
		ch=sc.nextInt();
		   switch(ch){
		    case 1:System.out.println("add="+(no1+no2));break;
		    case 2:System.out.println("sub="+(no1-no2));break;
		    case 3:System.out.println("mult="+(no1*no2));break;
		    default:System.out.println("no match");break;

		   }
	}
}