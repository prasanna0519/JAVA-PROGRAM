package prepinsta;
import java.util.*;

public class CaptilizeDecaptalize {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		char ch = sc.next().charAt(0);
		String result = "";
		for(int i=0;i<str.length();i++) {
			char c = str.charAt(i);
			if(c==ch) {
				c = Character.toUpperCase(c);
			}
			result+=c;
		}
		System.out.println(result);

	}

}
