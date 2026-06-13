package Interface;

interface Animal1
{
	 void sound();
}

class Dog implements Animal1{
	public void sound()
	{
		System.out.println("bow bow");
	}
}
public class Animal {

	public static void main(String[] args) {
		Animal1 a = new Dog();
		a.sound();

	}

}
