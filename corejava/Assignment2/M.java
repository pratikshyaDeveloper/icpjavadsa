class A{
	void add(int a,int b){
		System.out.print("sum:"+(a+b));
	}
	void add(int a,int b,int c){
		System.out.print("sum:"+(a+b+c));

	}
	void add(double a,double b){
		System.out.println("Sum:"+(a+b));
	}
}
class Main{
	public static void main(String args[]){
		A ob=new A();
		ob.add(10,20);
		ob.add(14,15,16);
		ob.add(2.5,6.9);
	}
}