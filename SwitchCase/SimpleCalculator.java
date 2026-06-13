package SwitchCase;
import java.util.*;

public class SimpleCalculator {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number 1 :");
		int a = sc.nextInt();
		System.out.print("Enter a number 2 :");
		int b = sc.nextInt();
		
		System.out.print("Enter the operators --> (+ , - , * , / ) : ");
		
		char ch = sc.next().charAt(0);
		
	    int result;
	 
	switch(ch)
	{
	case '+':
		result = a + b;
		System.out.println("addition of a and b :" + result);
		break;
	case '-':
		result = a - b;
		System.out.println("substraction of a and b :" + result);
		break;
	case '*':
		result = a * b;
		System.out.println("multiplication of a and b :" + result);
		break;
	case '/':
		result = a / b;
		System.out.println("division of a and b :" + result);
		break;
	default:
		System.out.println("Invalid");
		
	}

	}

}
