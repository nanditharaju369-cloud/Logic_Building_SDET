package Coding_2026;

public class Reverse_word {
	
	public static void main(String args[]) {
		
	
	String input="I love coding";
	String words[]=input.split(" ");
	StringBuilder result=new StringBuilder();
	
	for(int i=words.length-1;i>=0;i--) {//
		
		String w=words[i];
		StringBuilder word=new StringBuilder();
		for(int j=w.length()-1;j>=0;j--) {
			word.append(w.charAt(j));
			
		}
		result.append(word).append(" ");
		
	}
	
	System.out.println(result.toString());
}
}