package Array;

import java.util.Arrays;

public class ArrayRotation {

    public static void leftRotate(int[] arr, int d) {
        int n = arr.length;

        for (int i = 0; i < d; i++) {

            int temp = arr[0];   // store first element

            for (int j = 0; j < n - 1; j++) {
                arr[j] = arr[j + 1];   // shift left
            }

            arr[n - 1] = temp;   // move first element to end
        }
    }

    public static void rightRotate(int[] arr, int d) {

        int n = arr.length;

        for(int i = 0; i < d; i++) {

            int temp = arr[n - 1];   // store last element

            for(int j = n - 1; j > 0; j--) {
                arr[j] = arr[j - 1]; // shift right
            }

            arr[0] = temp;  // move last element to first
        }
    }
    

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        rightRotate(arr, 1);

        System.out.println(Arrays.toString(arr));
    }
}