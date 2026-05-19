package Coding_2026;

import java.util.HashMap;
import java.util.Map.Entry;

public class FrequencySpecialChar {

	public static void main(String[] args) {
		String str="mfd&6g#g#!";
		char[] ch=str.toCharArray();
		StringBuilder sb=new StringBuilder();
		
		HashMap<Character, Integer> map=new HashMap();
		
		for(char c:ch) {
			
			if(!Character.isLetterOrDigit(c)) {
				map.put(c, map.getOrDefault(c, 0)+1);
			}
		}
		
		for(Entry<Character,Integer>output:map.entrySet()) {
			System.out.println(output);
		}

	}

}
