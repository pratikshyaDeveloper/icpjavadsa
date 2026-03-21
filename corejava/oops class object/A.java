class A{
	int x,y;
	A(int x,int y){
	  x=x;
	  y=y;
	}
	void show(){
	System.out.print(x+" "+y);

	}
	public static void main(String args[]){
	  A a =new A(4,5);
	  a.show();
	}

}