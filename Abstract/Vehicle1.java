package Abstract;

abstract class Vehicle{
	abstract void start();
}

class Car extends Vehicle{
	void start() {
		System.out.println("vehicle");
	}
}
class Bike extends Vehicle{
	void start() {
		System.out.println("Bike");
	}
}

public class Vehicle1 {

	public static void main(String[] args) {
		Vehicle car = new Car();
		Vehicle  bike = new Bike();
		car.start();
		bike.start();
		
		

	}

}
