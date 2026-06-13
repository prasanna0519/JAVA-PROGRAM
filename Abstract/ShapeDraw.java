package Abstract;

abstract class Shape
{
	abstract void draw();
}
 class Circle extends Shape
{
	void draw()
	{
		System.out.println("Drawing Circle");
	}
}
 class Rectangle extends Shape
 {
	 void draw()
	 {
		 System.out.println("Drawing Rectangle");
	 }
 }

public class ShapeDraw {

	public static void main(String[] args) {
		Shape cr = new Circle();
		Shape rec = new Rectangle();
		cr.draw();
		rec.draw();
		

	}

}
