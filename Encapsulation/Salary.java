package Encapsulation;
import java.util.*;

class Employee
{
	private int salary;
	
	public void setSalary(int salary)
	{
		if(salary>0)
		{
			this.salary=salary;
		}
		else
		{
			System.out.println("accept only positive ");
		}
	}
	public int getSalary()
	{
		return salary;
	}
}

public class Salary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Employee em = new Employee();
		System.out.println("Enter the salary:");
		int sal = sc.nextInt();
		em.setSalary(sal);
		System.out.println(em.getSalary());
		

	}

}
