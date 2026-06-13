package Array;

public class InsertInArray {

	public static void main(String[] args) {
		int[] arr = new int[10];
        int n = 5;

        arr[0] = 11;
        arr[1] = 12;
        arr[2] = 13;
        arr[3] = 14;
        arr[4] = 15;

        int position = 5;
        int element = 25;

        for(int i = n; i > position; i--) {
            arr[i] = arr[i-1];
        }

        arr[position-1] = element;
        n++;

        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

	}

}
