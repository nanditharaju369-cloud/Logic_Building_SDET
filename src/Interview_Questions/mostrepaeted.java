package Interview_Questions;

import java.util.HashMap;
import java.util.Map.Entry;

public class mostrepaeted {

	public static void main(String[] args) {
		String str="jajjjabjbbbva";
		char[] ch=str.toCharArray();
		HashMap<Character,Integer> map=new HashMap<>();
		for(char c:ch) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}
			else {
				map.put(c, 1);
			}
		}


		int max_count=0;
		char max_char=0;
		for(Entry<Character, Integer>intt :map.entrySet()) {
			if(intt.getValue()>max_count) {
				max_count=intt.getValue();
				max_char=intt.getKey();

			}
	}


		System.out.print(max_count+" "+ max_char);
	}

}
