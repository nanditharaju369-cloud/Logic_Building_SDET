package Coding_2026;

import java.util.HashSet;
import java.util.Set;

public class Removeduplicatechar {

	public static void main(String[] args) {
	String str="mmjava";
	char[] ch=str.toCharArray();
StringBuilder sb=new StringBuilder();

Set<Character> set=new HashSet<Character>();

for(char c:ch) {
	if(set.add(c)) {
		sb.append(c);
	}
}
System.out.println(sb.toString());
	}

}
