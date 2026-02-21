class Employee
{
	private String name;
	private int age;
	private double height;
	private double salary;
	private double weight;
	 void init()
	 {
         name="muna";
         age=21;
         height=5.3;
         weight=55;
         salary=70000;

	 }
	 void disp()
	 {
	     System.out.println("my name="+name);
	     System.out.println("my age="+age);
	     System.out.println("my height="+height);
	     System.out.println("my weight="+weight);
	     System.out.println("my salary="+salary);
	 
	 
	 }
}
class Oop7
{
	public static void main(String arg[])
	{
	      Employee e=new Employee();
	    
	     e.init();
	     e.disp();
	      

	}
}