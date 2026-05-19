package Coding_2026;

import java.util.HashMap;
import java.util.Map.Entry;

public class OCuurence_word {

	public static void main(String[] args) {
		String str=" man is not a man of which  aman ";
		occurenec(str,"man");
	}
	
	
	public static void occurenec(String str,String search) {
		int count=0;
		String[] arr=str.split(" ");
	for(String words:arr) {
		if(words.equals(search)) {
			count++;
		}
	}
	
	System.out.println("Occurence of "+search+" is" +count+ "times");
		
	}

}
