package Coding_2026;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class FrequencyofCharacter {

	public static void main(String[] args) {
		String str="Saibaba";
		char ch[]=str.toCharArray();
		HashMap<Character,Integer> freq=new HashMap<Character,Integer>();
		for(char c:ch) {
			//If c is already present in the map → return its current value
			//If c is NOT present → return 0--0+1 returns or saved as 1
			freq.put(c, freq.getOrDefault(c, 0)+1);
		}
		
		for(Entry<Character, Integer> aa:freq.entrySet()) {
			System.out.println(aa.getKey() +" "+ aa.getValue());
		}
	}

}
