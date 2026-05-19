package Interview_Questions;

import java.util.HashMap;
import java.util.Map;

public class countofCharacter_string {

	public static void main(String[] args) {
		countofchar("Saibabaa");

	}



	public static void countofchar(String str) {

		char chararry[]=str.toCharArray();
		Map<Character,Integer> wap=new HashMap<>();
		for(char c:chararry) {
			if(wap.containsKey(c)) {
				wap.put(c, wap.get(c)+1);
			}

			else {
				wap.put(c, 1);
			}
		}

		for(Map.Entry<Character,Integer> ent: wap.entrySet()) {
			System.out.println(ent.getKey()+":"+ent.getValue());
		}

	}
	}


