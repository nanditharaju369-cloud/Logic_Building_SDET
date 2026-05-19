package Coding_2026;

import java.util.HashMap;
import java.util.Map.Entry;

public class Unique_Character {

	public static void main(String[] args) {
		String word="Daddy";
		char[] ch=word.toUpperCase().toCharArray();

		
		HashMap<Character,Integer> str=new HashMap<>();
		for(char inp:ch) {
			str.put(inp, str.getOrDefault(inp, 0)+1);
		}
		
		for(Entry<Character, Integer> s: str.entrySet()) {
			if(s.getValue()==1) {
				System.out.println(s.getKey());
			//	break;//If you want first non repeating character
			}
		}
	}

}
