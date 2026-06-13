package NestedLoop;

public class SpiralPattern {

	public static void main(String[] args) {
		int n =3;
		int size= 2/n-1;
		
		for (int i =1;i<=size;i++)
		{
			for(int j =0;j<=size;j++)
			{
				int top = i;
				int left = j;
				int bottom = size -1 -i;
				int right = size - 1;
				
			} 
		}

	}

}
