package Encapsulation;
import java.util.*;

class Details{
	private String name;
	private int age;
	
	public void setName(String name)
	{
		if(name.length()>=3)
		{
			this.name=name;
		}
		else
		{
			System.out.println("Name must be at least 3 letters!");
		}
	}
	public void setAge(int age)
	{
		if(age>=18)
		{
			this.age=age;
		}
		else
		{
			System.out.println("Age must be greater than 18!");
		}
	}
	
	public void showDetails()
	{
		if(name!=null && age >0)
		{
			System.out.println("Name: " + name + ", Age: " + age);
		}
		else
		{
			System.out.println("Invalid details!");

		}
	}
}

public class Encapsulation {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	for(int i =1;i<=3;i++)
	{
		System.out.println("Enter name for person " + i + ":");
        String name = sc.nextLine();

        System.out.println("Enter age for person " + i + ":");
        int age = sc.nextInt();
        sc.nextLine(); // consume newline

        Details d = new Details();
        d.setName(name);
        d.setAge(age);
        d.showDetails();

	}
		

	}

}
