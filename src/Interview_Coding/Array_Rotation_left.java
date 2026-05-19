package Interview_Coding;

import java.util.Arrays;

public class Array_Rotation_left {

	public static void main(String[] args) {
	
		int arr[]= {3,4,5,6,7,8,9};
		int n=3;
		int k=n%arr.length;
		int left=0;
		int right=arr.length-1;
		
		
		reverse(arr,0,k-1);
		reverse(arr,k,right);
		reverse(arr,left,right);
		
		System.out.println(Arrays.toString(arr));
		//6,7,8,9,3,4,5
	}

	private static int[] reverse(int[] arr, int left, int right) {
		int temp = 0;
		while(left<right) {
		temp=arr[left];
		arr[left]=arr[right];
		arr[right]=temp;
		left++;
		right--;
		
	}
	
	return arr;
}
}
