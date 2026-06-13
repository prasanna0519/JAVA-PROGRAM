package SingleInheritance;

class Person{
	String name;
	int age;
}
class Student extends Person{
	void Details()
	{
		System.out.println(name);
		System.out.println(age);
	}
}
public class StudentDetail {

	public static void main(String[] args) {
		Student std = new Student();
		std.name="parsanna";
		std.age =20;
		std.Details();

	}

}
