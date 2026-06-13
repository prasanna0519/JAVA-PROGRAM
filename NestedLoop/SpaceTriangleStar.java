package NestedLoop;

public class SpaceTriangleStar {

	public static void main(String[] args) {
		
	int n=5;
		for(int i=0;i<n;i++){//5
		    for(int s=0;s<(n-(i+1));s++){
		    	System.out.print("_ ");
		    }
		    for(int j=0;j<i+1;j++){
		       System.out.print("* "); 
		    	
		    }
		    System.out.println();
		}
	} 

}
