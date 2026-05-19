package Coding_2026;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class Non_Repetitive {

	public static void main(String[] args) {
		String str="ttrhfpkkew";
		//int count=0;
		
		char[] ch=str.toCharArray();
		
		//HashMap<Character, Integer> map=new HashMap<Character, Integer>();
		HashMap<Character, Integer> map=new LinkedHashMap<Character, Integer>();
		
		for(char c:ch) {
			
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		for(Entry<Character,Integer>output:map.entrySet()){
			if(output.getValue()==1) {
				System.out.println(output.getKey());
				break;//first non repetitive
			}
		}
		
		
	}

}
