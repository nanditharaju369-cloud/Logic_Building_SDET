package Interview_Coding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class integer_code {

	public static void main(String[] args) {
		int arr[]= {4,5,7,3,8,2,99,11,14,67};
		int temp;
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]<arr[j]) {
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
			
		}
		System.out.println(Arrays.toString(arr));
		//Collections.sort(new ArrayList<T>(arr));
	}

}
