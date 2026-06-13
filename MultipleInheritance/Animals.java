package MultipleInheritance;

class Animal{
	void eat() {
		System.out.println("Animals are mammals");
	}
}
class Mammals extends Animal{
	void walk() {
		System.out.println("Dogs are animals");
	}
}
class Dog extends Mammals{
	void bark()
	{
		System.out.println("Dogs are mammals");
	}
	
}


public class Animals {

	public static void main(String[] args) {
		Dog d = new Dog();
		d.eat();
		d.walk();
		d.bark();
	}

}
