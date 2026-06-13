package Encapsulation;
import java.util.*;

class Mobile
{
	private String brand;
	private int price;
	
	public void setBrand(String brand)
	{
		this.brand=brand;
	}
	public String getBrand()
	{
		return brand;
	}
	public void setPrice(int price)
	{
		this.price=price;
	}
	public int getPrice()
	{
		return price;
	}
}

public class MobilePhone {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Mobile mob = new Mobile();
		System.out.println("Enter Brand:");
		String br = sc.nextLine();
		System.out.println("Enter the price:");
		int pr = sc.nextInt();
		
		mob.setBrand(br);
		mob.setPrice(pr);
		
		System.out.println("Brand:"+mob.getBrand());
		System.out.println("Price:"+mob.getPrice());
		
	}

}
