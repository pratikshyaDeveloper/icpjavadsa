class Test
{
	 void show()
	{
	    System.out.println("nonstatic show method ");
	}
	public static void main(String arg[])
	{
	     // show(); error  
	      //Test.show(); error 
	      Test t=new Test();
	      t.show(); //by objectrefernce
	      new Test().show() ; //by nameless object
	}
}
