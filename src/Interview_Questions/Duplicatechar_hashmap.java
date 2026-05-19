package Interview_Questions;

import java.util.HashMap;
import java.util.Map;

public class Duplicatechar_hashmap {


	public static void main(String[] args) {

		   String string = "Hello World";
	        System.out.println("The given string is: " + string);
	        char s[] = string.toCharArray();
	        Map<Character, Integer> map = new HashMap<>();
	        for(char c: s) {
	            if(map.containsKey(c)) {
	                map.put(c,map.get(c) + 1);
	            }
	            else{
	                map.put(c , 1);
	            }
	        }
	        System.out.print("The duplicate characters in the string are: ");
	        for(Map.Entry<Character,Integer> entry : map.entrySet()) {
	            if(entry.getValue() > 1) {
	                System.out.print(entry.getKey() + " ");
	            }
	        }
	    }

	}

