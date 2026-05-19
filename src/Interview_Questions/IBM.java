package Interview_Questions;

import java.util.Arrays;

public class IBM {

	public static void main(String[] args) {
		int[] arr={90,55,46,76,45,23,100};
		int temp=0;

		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
		{
				if(arr[i]>arr[j])
		{
		temp=arr[i];//90
		arr[i]=arr[j];//55
		arr[j]=temp;
		}}}




		//for(int i=0;i<arr.length;i++)
		//{
		//	System.out.println(arr[i]);
		//
		System.out.println(Arrays.toString(arr));



		}
		}





