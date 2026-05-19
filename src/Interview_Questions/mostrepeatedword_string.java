package Interview_Questions;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class mostrepeatedword_string {

	public static void main(String[] args) {
		Countofwords(" word is a word word in map map the in map of map");

	}

public static  void Countofwords(String str) {


		String words[]= str.split(" ");
	 HashMap<String,Integer> map=new HashMap<>();
	 for(String word:words) {
		 if(map.get(word)==null) {
			 map.put(word, 1);


		 }
		 else {
			 map.put(word, map.get(word)+1);
		 }
	 }

	 
	 int max_count=0;
	String max_word=" ";
	for(Entry<String, Integer> snt:map.entrySet()) {
		if(snt.getValue()>max_count) {
			max_count=snt.getValue();
			max_word=snt.getKey();
		}
		
	}
	
	System.out.print(max_count+" "+max_word);
		
	}
}
