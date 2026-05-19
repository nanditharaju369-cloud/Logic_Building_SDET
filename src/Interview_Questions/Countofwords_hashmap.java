package Interview_Questions;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Countofwords_hashmap {

	public static void main(String[] args) {
		Countofwords("I love love you sai baba");


	}

	public static  void Countofwords(String str) {


		String words[]= str.split(" ");
	 HashMap<String,Integer> map=new HashMap<>();
	 for(String word:words) {
		 if(map.containsKey(word)) {
			 map.put(word, map.get(word)+1);

		 }
		 else {
			 map.put(word, 1);
		 }
	 }
	 Set<Entry<String,Integer>> entrset=map.entrySet();
	 for(Map.Entry<String,Integer> ent: entrset) {
		 System.out.println(ent.getKey()+":"+ent.getValue());



	 }
	}

}




