class Test
{
	static void show()
	{
	    System.out.println("static show method ");
	}
	public static void main(String arg[])
	{
	      show(); //by directly     better   
	      Test.show(); //by classname
	      Test t=new Test();
	      t.show(); //by objectrefernce
	      new Test().show() ; //by object
	}
}