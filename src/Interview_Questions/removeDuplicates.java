package Interview_Questions;

import java.util.HashSet;
import java.util.Iterator;

public class removeDuplicates {

	public static void main(String[] args) {

		int[] arr= {1,1,2,2,3,3};

		 HashSet < Integer > set = new HashSet < > ();
	        for (int element : arr) {
	            set.add(element);
	        }
	        Iterator<Integer>it=set.iterator();
	        while(it.hasNext()) {
	        	int a=it.next();
	        	System.out.print(a);
	        }

	}
}

