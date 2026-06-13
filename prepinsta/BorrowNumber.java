package prepinsta;
import java.util.*;

public class BorrowNumber {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int num1=sc.nextInt();
	int num2 =sc.nextInt();
	int count =0;
	int borrow =0;
	if(num1<num2) {
		System.out.println("Not Valid");
	}
	else {
		
		while(num1!=0 && num2!=0) {
			int digit1 = num1%10;
			int digit2 =num2%10;
			digit1=digit1-borrow;
			if(digit1<digit2) {
				count++;
				borrow=1;
			}
			else
				borrow =0;
			
			num1 = num1/10;
			num2=num2/10;
		}
		
	}
	System.out.println(count);

	}

}
