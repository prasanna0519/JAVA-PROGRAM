package prepinsta;
import java.util.*;

public class MakeAPalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		/*String rev="";
		for(int i=str.length()-2;i>=0;i--) {
			
				rev=rev+str.charAt(i);					
				
			}
		
		System.out.println(rev);*/
		for(int i=0;i<str.length();i++) {
		    int l=i,r=str.length()-1;

		    while(l<r && str.charAt(l)==str.charAt(r)) {
		        l++;
		        r--;
		    }

		    if(l>=r) {
		        String prefix = str.substring(0,i);

		        for(int i1=prefix.length()-1;i1>=0;i1--) {
		            System.out.print(prefix.charAt(i1));
		        }
		        break;   // ✅ VERY IMPORTANT
		    }
		}

	}}
