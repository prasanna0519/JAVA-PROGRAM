package Abstract;

abstract class Animal
{
	abstract void sound();
}
class Dog extends Animal
{
	void sound() {
		System.out.println("bow bow");
	}
}
class Cat extends Animal
{
	void sound()
	{
		System.out.println("meow meow");
	}
}

public class AnimalSound {

	public static void main(String[] args) {
		Animal an = new Dog();
		Animal ani = new Cat();
		an.sound();
		ani.sound();
		
		

	}

}
