interface class A {
	void show();
	int x=20;
}
class B implements A{
	public void show();
	{
    	System.out.println("show method ");
    }
   
}
class Test
{
	public static void main(String arg[])
	{
		A ob=new B();
		ob.show();
		System.out.println(A.x);
		System.out.println(B.x);
	}

}