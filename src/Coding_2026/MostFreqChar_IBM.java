package Coding_2026;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class MostFreqChar_IBM {

	public static void main(String[] args) {
		 String str="cmadamcc";
		int max=0;
		char result=' ';
		
	char[] ch=str.toCharArray();
	
	LinkedHashMap<Character,Integer> map=new LinkedHashMap<Character,Integer>();
	
	for(char c:ch) {
	map.put(c, map.getOrDefault(c, 0)+1);

	}
	
	for(Entry<Character,Integer> out:map.entrySet()) {
		if(out.getValue()>max) {
			max=out.getValue();
			result=out.getKey();

		}
	}
	System.out.println(max+" "+result);

}
}
