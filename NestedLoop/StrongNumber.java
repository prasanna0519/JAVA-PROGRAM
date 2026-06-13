package NestedLoop;

public class StrongNumber {

	public static void main(String[] args) {
		
		int num = 145;
		int fact=1,sum;
		
		for(int i = 1;i!=0;i++)
		{
			int rem = num%10;
			for (int j = 1;j<=rem;j++)
			{
				fact=fact*j;
				num = num/10;
			}
			sum = rem+fact;
			System.out.println(sum);
		}
		
		
		
		System.out.println(fact);
		
		
	}

}
