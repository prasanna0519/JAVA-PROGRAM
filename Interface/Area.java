package Interface;

interface Area1
{
	
	void area();
}

class Circle implements Area1
{
	int r=5;
	public void area()
	{
	System.out.println(3.14*r*r);	
	}
}

class Rectangle implements Area1 {
	int l=5;
	int b=7;
	public void area()
	{
		System.out.println(l*b);
}

public class Area {

	public static void main(String[] args) {
		Area1 a = new Circle();
		Area1 b = new Rectangle();
		a.area();
		b.area();
		
	}
}
}
