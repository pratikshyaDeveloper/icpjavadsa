 abstract class A
{
   abstract void show();
} 
 class B extends A
{
      void show()
      {
      	System.out.println("show method ");
      }
}

class Test
{
	public static void main(String arg[])
	{
		A ob=new B(); //upcasting
		ob.show();
	}
}