import java.util.Scanner;
abstract class Shape{
	abstract void area();
	abstract void peri();
}
class Rectangle extends Shape{
	int L,B;
	public Rectangle(int l,int b){
		super();
		L=1;
		B=b;
	}
	public Rectangle(){
		super();

	}
	void area(){
		System.out.println("area of Rectangle+"+L*B);

	}
	void peri(){
		System.out.println("perimeter of a rectangle="+2*(L+B));
	}
}
public class MyTest{
	public static void main(String args[]) throws Exception{
		Shape s= new Rectangle(5,7);
		s.area();
		s.peri();
	}
}