class Vehicle{
	void speed(){
		System.out.println("Maximum speed");
	}
}
class Car extends Vehicle{
	void speed(){
		System.out.println(" Car Maximum speed");
	}
}
class Bike extends Vehicle{
	void speed(){
		System.out.println(" Bike Maximum speed");
	}
}
class Ex{
	public static  void main(String args[]){
		 Vehicle v=new Car();
         v.speed();
         v=new Bike();
         v.speed();

	}
}