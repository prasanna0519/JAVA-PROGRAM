package SingleInheritance;

class Vehicle
{
	void fuelType() {
		System.out.println("petrol");
		
	}
}
class Bike extends Vehicle {
	void speed()
	{
		System.out.println("100");
	}
}

public class Transport {

	public static void main(String[] args) {
		Bike v =  new Bike();
		v.fuelType();
		v.speed();
		
		
	}

}
