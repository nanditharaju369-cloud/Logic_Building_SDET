package Coding_2026;

import java.util.Arrays;

public class Array_Rotaion_left {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5,6,7};
		//Output=5,6,7,,1,2,3,4
		int left=0;
		int right=arr.length-1;
		int n=2;
		int k=n%arr.length;//to make sure the n fits into the array size, even if we give 10
		
		arr=reverse(arr,0,k-1);//0,1,2
		System.out.println(Arrays.toString(arr));
		
		arr=reverse(arr,k,arr.length-1);
		System.out.println(Arrays.toString(arr));
		
		
		arr=reverse(arr,left,right);
		System.out.println(Arrays.toString(arr));
		
	}

	private static int[] reverse(int[] arr,int left, int right) {
		
		int temp;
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

