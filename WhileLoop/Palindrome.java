
package WhileLoop;
import java.util.*;

public class Palindrome {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter a number:");
	int n = sc.nextInt();
		
		
		int sum = 0;
		int temp = n;
		
		while(n>0)
		{
			int r = n%10;
			sum = sum*10+r;
			n= n/10;
			
		}
       if (temp==sum)
    	   System.out.println("it is palindrome");
       else
    	   System.out.println("it is not palindrome");
    	   
	}

}
