package Array;

public class DeletionInArray {

	public static void main(String[] args) {
		int[] arr = new int[10];
        int n = 5;

        arr[0] = 11;
        arr[1] = 12;
        arr[2] = 13;
        arr[3] = 14;
        arr[4] = 15;

        int position = 2;
        for(int i=position-1;i<n-1;i++) {
        	arr[i]=arr[i+1];
        }
        n--;
        for(int i=0;i<n;i++) {
        	System.out.print(arr[i]+" ");
        }

	}

}
