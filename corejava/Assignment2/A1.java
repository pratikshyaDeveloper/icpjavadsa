interface A{
	void show();
	

}
interface B {
	void display();
	
}
class C implements A,B  {
     public void show(){
       System.out.println("Class A");
     }
	public void display(){
	   System.out.println("Class B");
	}
}

class Test{
	public static void main(String args[]){
		C ob =new C();
		ob.show();
		ob.display(); 
	}
}