package NestedLoop;

public class OneTen {

	public static void main(String[] args) {
		
		int n=5;
		
		
		
		for (int i=1;i<=n;i++)
		{
			int currentstart = i;
			int jump=4;
			for (int j=1;j<=i;j++)
			{
				System.out.print(currentstart);
				currentstart = currentstart+jump;
				jump--;
				
			}
			System.out.println(" ");
		}
		

	}

}
