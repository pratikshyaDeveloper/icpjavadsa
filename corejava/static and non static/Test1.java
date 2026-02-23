class Test1
{
    void f1()
    {

	  System.out.println("f1 method non static ");
    }
     static void f2()
    {

	  System.out.println("f2 method static ");
    }
    void show()
	{
	    System.out.println("nonstatic show method ");
	    f2(); // directly
	    Test1.f2(); //by classname
	    Test1 t2=new Test1(); // valid    (not requried)
	    t2.f2(); // not requried
        System.out.println("");
        f1(); //direct  better
        t2.f1(); //not reuired

	}
	public static void main(String arg[])
	{
	      
	      Test1 t=new Test1();
	      t.show(); //by objectrefernce
	     
	}
}

