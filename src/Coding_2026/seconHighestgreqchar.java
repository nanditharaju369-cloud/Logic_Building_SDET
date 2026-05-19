package Coding_2026;

import java.util.HashMap;
import java.util.Map;

public class seconHighestgreqchar {

	public static void main(String[] args) {
		 String str = "aaabbbbccddeee";

	        // Step 1: Store frequency of each character
	        HashMap<Character, Integer> hMap = new HashMap<>();

	        for (char ch : str.toCharArray()) {

	            hMap.put(ch, hMap.getOrDefault(ch, 0) + 1);
	        }

	        System.out.println("Character Frequency : " + hMap);

	        // Step 2: Find first and second maximum frequency
	        int firstMaxFrequency = 0;
	        int secondMaxFrequency = 0;

	        for (Map.Entry<Character, Integer> entrySet : hMap.entrySet()) {

	            int currentFrequency = entrySet.getValue();

	            if (currentFrequency > firstMaxFrequency) {

	                secondMaxFrequency = firstMaxFrequency;
	                firstMaxFrequency = currentFrequency;
	            }

	            else if (currentFrequency > secondMaxFrequency
	                    && currentFrequency < firstMaxFrequency) {

	                secondMaxFrequency = currentFrequency;
	            }
	        }

	        System.out.println("Second Max Frequency : "
	                + secondMaxFrequency);

	        // Step 3: Print character having second highest frequency
	        System.out.println("Second Most Frequent Character : ");

	        for (Map.Entry<Character, Integer> entrySet : hMap.entrySet()) {

	            if (entrySet.getValue() == secondMaxFrequency) {

	                System.out.println(entrySet.getKey());
	            }
	        }

	}

}
