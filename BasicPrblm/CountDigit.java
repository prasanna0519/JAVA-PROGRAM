package BasicPrblm;
import java.util.*;

public class CountDigit {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number:");
		int num = sc.nextInt();
		int num1 = num;
		
		int count = 0;
		
		int i = 0;
		while (num != 0)
		{
			num /= 10;
			count++;
		}
		
		System.out.println("number of digits:" + count);
		System.out.println(num1);
		}

}
