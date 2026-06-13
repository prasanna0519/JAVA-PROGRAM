package String;
import java.util.*;

public class CharAscii {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char ch = sc.next().charAt(0);
		int val = (int)ch;
		 if( val >=65 && val<=90 || val >= 96 && val <=122)
		{
		  System.out.println("Yes");
		}
		 else
		 {
			 System.out.println("No");
		 }
	}

}
