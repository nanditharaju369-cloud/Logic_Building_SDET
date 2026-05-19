package Interview_Questions;

import java.util.Arrays;

public class wave {

	public static void main(String[] args) {
		int arr[] = {20, 10, 8, 6, 4, 2};
		int len=arr.length;
		int temp=0;
		for(int i=0;i<len;i++) {
			for(int j=i+1;j<len;j++) {
				if(arr[i]<arr[j]) {
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;

				}
			}
		}
		System.out.println(Arrays.toString(arr));
		int swap=0;
		for(int k=0;k<arr.length-1;k=k+2) {

				swap=arr[k];
				arr[k]=arr[k+1];
				arr[k+1]=swap;


		}

		System.out.println(Arrays.toString(arr));
	}

}

