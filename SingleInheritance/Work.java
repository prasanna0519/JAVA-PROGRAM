package SingleInheritance;

class Employee{
	void work() {
		System.out.println("Employee");
	}
}
class Manager extends Employee{
	void work()
	{
		System.out.println("Add Manager");
	}
}

public class Work {

	public static void main(String[] args) {
		Employee em = new Manager();
		em.work();

	}

}
