import java.util.Scanner;
class String3
{
	public static void main (String args[])
	{
		String s="welcome";
		System.out.println(s.equals("welcome"));  //true
		System.out.println(s.equals("wELcome"));  //false
		System.out.println(s.equalsIgnoreCase("wElcome"));   //true
		System.out.println(s.equalsIgnoreCase("wlcome"));    //false
		

	}
}