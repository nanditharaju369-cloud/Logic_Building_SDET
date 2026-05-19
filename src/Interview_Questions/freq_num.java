package Interview_Questions;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class freq_num {

	public static void main(String[] args) {
		int[] num= {20,34,20,34,34,56};
		HashMap<Integer,Integer> map=new HashMap<Integer, Integer>();
		for(int i:num) {
			if(map.containsKey(i)) {
				map.put(i, map.get(i)+1);
			}
			
			else {
				map.put(i, 1);
			}
			
			
		}
	
	for(Map.Entry<Integer, Integer> freq:map.entrySet()) {
		
		if(freq.getValue()>1) {
			System.out.println(freq.getKey()+":"+freq.getValue());
		}
		}
	
}
}
