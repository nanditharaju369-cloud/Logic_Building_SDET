package Coding_2026;

import java.util.Arrays;

public class Sort_Numbers {

	public static void main(String[] args) {
		
int arr[]= {45,43,22,11,56,43};
sorting(arr);
	}
	
	public static void sorting(int[] arr) {
		
		for(int i=0;i<arr.length;i++) 
		{
			for(int j=i+1;j<arr.length;j++) 
			{
				if(arr[i]>arr[j])
				{
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		
		System.out.println(Arrays.toString(arr));
	}

}
