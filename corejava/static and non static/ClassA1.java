class A1
{
	static void show()
	{
	    System.out.println("static show method ");
	}
  void look()
	{
	    System.out.println(" non static look method ");
	}
	
}

class Test
{

     void disp()
     {
           A1.show(); 
           //A1.look();  error
           A1 ob=new A1();
           ob.show(); //valid not recommand
           ob.look();
     }
	public static void main(String arg[])
	{
	     Test t=new Test();
	     t.disp();
	}  

}
