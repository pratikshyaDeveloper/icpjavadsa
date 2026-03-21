class A{
	void show()
	{
		System.out.println("Hii");

	}

}
class B extends A
{
	void disp(){
		System.out.println("Bye");

	}
}
class Test{
	B b=new B();
	b.show();
	b.disp();
	
}