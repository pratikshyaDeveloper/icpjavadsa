class Employee
{
	 private String name;  
	  private int age;
	   private   double height;
	   private   double weight;
	   private double salary;
     void set(String n,int a,double h, double w,double s)    //initlization
     {
          
         name=n;
         age=a;
         height=h;
         weight=w;
         salary=s;
     }
     void disp()
     {
        System.out.println("my name= "+name);
         System.out.println("my age= "+age);
          System.out.println("my height= "+height);
          System.out.println("my weight= "+weight);
          System.out.println("my salary= "+salary);
     }
}
class Test
{
	public static void main(String arg[])
	{

	   Employee e=new Employee();
	   e.set("ram",23,5.3,60,40000);
	 
	  Employee e1=new Employee();
	   e1.set("kuna",26,5.6,65,60000);
	    e.disp();
	  e1.disp();
	   
	}
}