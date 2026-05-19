package Coding_2026;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class Remove_Duplicates_Set {

	public static void main(String[] args) {
		int arr[]= {45,35,20,50,10,70,10,45,35};
		
		Set<Integer> data=new LinkedHashSet<Integer>();
		
		for(int a:arr) {
			data.add(a);
		}
		
//converting set to Array
		int res[]=data.stream().mapToInt(Integer::intValue).toArray();	
		System.out.println(Arrays.toString(res));

		
		//Using Streams
		int des[]=Arrays.stream(arr).distinct().toArray();
		System.out.println(Arrays.toString(des));
	}

}
