package Coding_2026;
public class Zero_Right {
    public static void main(String[] args) {
        int[] arr = {1, 0, 2, 0, 3, 0, 4};

        int j = 0; // position to place next zero

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] != 0) {
                // swap
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                j++;
            }
        }

        // print
        for(int num : arr) {
            System.out.print(num + " ");
        }
    }
}