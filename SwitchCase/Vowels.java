package SwitchCase;
import java.util.*;
public class Vowels {

	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		System.out.println("Enter a character: ");
		char ch = sc.next().charAt(0);
		
		ch = Character.toLowerCase(ch);
		
		if (ch>= 'a' && ch <= 'z')
		{
		
		switch(ch)
		{
		case 'a' :
		case 'e' :
		case 'i' :
		case 'o' :
		case 'u' :
			System.out.println("vowel");
			break;
			
		default:
			System.out.println("consonant");
		
		
		}
	
	}
		else
			System.out.println("invalid input enter an alphabet");

}
}
