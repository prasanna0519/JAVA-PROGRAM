package MultipleInheritance;

class LivingBeing
{
	void live()
	{
		System.out.println("Living being");
	}
}
class Human1 extends LivingBeing {
	void talk()
	{
		System.out.println("Humans are Livingbeing");
	}
}

class Teacher extends Human1
{
	void teach() {
		System.out.println("Teachers can tech");
	}
}
public class Human {

	public static void main(String[] args) {
		Teacher tc = new Teacher();
		tc.live();
		tc.talk();
		tc.teach();

	}

}
