package Interview_Questions;

import java.util.HashMap;
import java.util.Map.Entry;

public class unique_char {

	public static void main(String[] args) {
		String str="madam";
		char chararray[]=str.toCharArray();
		int len=chararray.length;
		HashMap<Character,Integer>map=new HashMap<>();
		for(Character c:chararray) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}
			else
			{
				map.put(c, 1);

			}
		}

			for(Entry<Character, Integer> it:map.entrySet())
			{
				if(it.getValue()==1) {
					System.out.println(it.getKey());
				}
			}


	}

}
