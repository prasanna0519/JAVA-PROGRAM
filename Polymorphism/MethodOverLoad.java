package Polymorphism;

class Method
{
	int add(int a,int b)
	{
		return a+b;
	}
	int add(int a,int b, int c)
	{
		return a+b+c;
	}
}

public class MethodOverLoad {

	public static void main(String[] args) {
		Method m = new Method();
		System.out.println(m.add(10, 20));
		System.out.println(m.add(10,20,30));
	}

}
