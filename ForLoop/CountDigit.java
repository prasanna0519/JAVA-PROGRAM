package ForLoop;

public class CountDigit {

	public static void main(String[] args) {
		int num = 12345;
		int count = 0;
		
		
		for (int i=0; num != 0;  count++) {
			num /= 10;
		}

		 System.out.println("Number of digits: " + count);

		

	}

}
