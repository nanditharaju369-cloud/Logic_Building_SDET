package Interview_Questions;

import java.util.HashMap;
import java.util.Map.Entry;

public class hashmap {

	public static void main(String[] args) {
		HashMap<String,Integer>map=new HashMap<>();
		map.put("apple", 1);
		map.put("banana", 2);
		map.put("coin", 2);
		map.put("apple", 4);
		map.put(null, 6);

		for (Entry<String, Integer> ua : map.entrySet()) {
					System.out.println(ua.getKey()+ ":"+ ua.getValue());
				}


	}

}
