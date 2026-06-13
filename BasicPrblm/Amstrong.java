package BasicPrblm;
import java.util.*;

public class Amstrong {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a value:");
		int num = sc.nextInt();
		int num1 = num;
		int temp = num;
		//count of digit
		int count=0;
		while(num!=0)
		{
			num /= 10;
			count++;
		}
		//separate the digit and power it 
		int ans=0;
		while(num1 !=0)
		{
			int rem = num1 %  10 ;//seperate
			ans = ans+ (int)Math.pow(rem, count); // power
			num1 /= 10;
			
		}
		
		if (ans == temp)
			System.out.println("it is amstrong number");
		else
			System.out.println("it is not amstrong number");
	
	}

}

/*int sum = 0;
while(n >0)
{
	r=n%10;
	c=r*r*r;
	sum = sum + c;
	n = n/10;
	
	
}*/
