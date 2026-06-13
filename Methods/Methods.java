package Methods;

import java.util.Scanner;

class Women{
	void dress() {
		System.out.println("kurti");
		System.out.println("saree");
		System.out.println("maxi");
		System.out.println("jeans");
	}
}
class Men{
	void outfit() {
		System.out.println("shirt");
		System.out.println("jeans");
		System.out.println("dhotis");
		System.out.println("t shirts");
	}
}
public class Methods {

	public static void main(String[] args) {
		String men = null,women = null;
		Scanner sc=new Scanner(System.in);
		String name = sc.nextLine();
		Women w = new Women();
		Men m = new Men();
		switch(name.toLowerCase()) {
	    case "men":
	        m.outfit();
	        break;
	    case "women":
	        w.dress();
	        break;
	    default:
	        System.out.println("Invalid input!");
	}
		

	}

}
