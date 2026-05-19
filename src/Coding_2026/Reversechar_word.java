package Coding_2026;

public class Reversechar_word {

	public static void main(String[] args) {
		String str="code is fun";
		String[] arr=str.split(" ");
		StringBuilder sb=new StringBuilder();
		for(String x:arr) {
			for(int i=x.length()-1;i>=0;i--) {
				sb.append(x.charAt(i));
			}
			
			sb.append(" ");
		}
		
System.out.println(sb.toString());
	}

}
