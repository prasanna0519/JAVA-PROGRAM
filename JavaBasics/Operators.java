package JavaBasics;

import java.util.Scanner;

public class Operators {

	public static void main(String[] args) {
		
		
		Scanner in = new Scanner(System.in);
		
		char ch = in.next().charAt(0);
		
		int val = (int) ch;
		System.out.println(val);
		 
		
		if(val <= 65)
			System.out.println((char)(val+32));
	   else
		    System.out.println((char)(val-32));
		
		
	}

}
