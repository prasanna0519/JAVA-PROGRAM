package Encapsulation;
import java.util.*;
class Student1{
	private String name;
	private int age;
	
	public void setName(String name)
	{
		this.name=name;	
		}
	public String getName()
	{
		return name;
	}
	public void setAge(int age)
	{
		this.age=age;
	}
	public int getAge()
	{
		return age;
	}
}
	

public class Student {

	public static void main(String[] args) {
		Student1 std = new Student1();
		std.setName("prasanna devi");
		std.setAge(20);
		
		System.out.println("My name is:"+std.getName());
		System.out.println("I am "+std.getAge()+" "+"years old");
		
		
	}

}
