package NestedLoop;

public class DiamondPattern {

	public static void main(String[] args) {
		int n=5;
		for(int i=0;i<n;i++)
		{
			for (int s=0;s<(n-(i+1));s++)
			{
				System.out.print("_ ");
			}
			for(int j=0;j<((i*2)+1);j++)
			{
				System.out.print("* ");
			}
			
        System.out.println("");
		}
		for(int i=n-1;i>=0;i--)
		{
			for (int s=0;s<(n-i);s++)
			{
				System.out.print("_ ");
			}
			for(int j=0;j<((i*2)-1);j++)
			{
				System.out.print("* ");
			}
			
        System.out.println("");
		}

	}

}
