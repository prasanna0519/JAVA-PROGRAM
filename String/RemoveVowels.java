package String;
import java.util.*;

public class RemoveVowels {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		String str1 = str.replaceAll("[aeiou]","");
		System.out.println(str1);
		
			
	}

}
