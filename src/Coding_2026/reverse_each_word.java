package Coding_2026;

public class reverse_each_word {

	public static void main(String[] args) {

		String input = "My name is Nanditha";
		String[] words=input.split(" ");
		StringBuilder result=new StringBuilder();
		
		for(String w:words) {
			StringBuilder word=new StringBuilder();
			for(int i=w.length()-1;i>=0;i--) {
				word.append(w.charAt(i));
			}
			
			result.append(word).append(" ");
		}
System.out.println(result.toString());
	}
}
