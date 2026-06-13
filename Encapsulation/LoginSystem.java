package Encapsulation;
import java.util.*;

class Login
{
	private String username;
	private String password;
	
	public void setUsername(String username)
	{
		this.username=username;
	}
	public void setPassword(String password)
	{
		this.password=password;
	}
	public void validate()
	{
		if(username.equals("admin"))
		{
			System.out.println("Admin login successfully");
		}
		else
		{
			System.out.println("you are not an admin!");
		}
	}
}

public class LoginSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter username:");
		String name = sc.nextLine();
		System.out.println("Enter password:");
		String pass = sc.nextLine();
		Login log = new Login();
		log.setUsername(name);
		log.setPassword(pass);
		log.validate();
		
	}

}

