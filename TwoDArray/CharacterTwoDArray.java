package TwoDArray;
import java.util.*;

public class CharacterTwoDArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		char[][] word = new char[n][n];
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				word[i][j]=sc.next().charAt(0);
			}
		}
		
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				System.out.print(word[i][j]);
			}
			System.out.println(" ");
		}
		
		String find = sc.nextLine();ex
		int charInd=0;
		String empstr="";
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {//3
				empstr="";
				charInd=0;
				if(word[i][j]==find.charAt(charInd)) {//0
					empstr+=find.charAt(charInd);//l
					for(int k=i+1;k<n;k++) {
						charInd++;//4
						if(charInd<find.length() || find.charAt(charInd)!=word[k][j]) {
							break;
						}
						empstr+=find.charAt(charInd);//li
						
					}
					if(empstr==find) {
						System.out.println("Found");
						break;
					}
				}
			}
		}
	}

}