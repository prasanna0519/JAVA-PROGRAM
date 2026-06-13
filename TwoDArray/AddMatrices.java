package TwoDArray;

import java.util.Scanner;

public class AddMatrices {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter the number of rows:");
		int row = sc.nextInt();
		System.out.print("Enter the number of cols:");
		int col = sc.nextInt();
		int[][] a = new int[row][col];
		int[][] b = new int[row][col];
		int[][]sum = new int[row][col];
		
		System.out.println("Enter the A array:");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				a[i][j]=sc.nextInt();
			}
			System.out.println(" ");
		}
		
		System.out.print("Enter the B array:");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				
				b[i][j]=sc.nextInt();
			}
			System.out.println(" ");
		}
		
		
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
			    sum[i][j]=a[i][j]+b[i][j];
			}
			System.out.println(" ");
		}
		
		System.out.println("Sum of array A and B:");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.print(sum[i][j] + " ");
			}
			System.out.println(" ");
		}
		
}
}
