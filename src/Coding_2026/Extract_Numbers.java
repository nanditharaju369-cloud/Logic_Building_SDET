package Coding_2026;

public class Extract_Numbers {

	public static void main(String[] args) {
		String str="Coding202d6";
		char[] ch=str.toCharArray();
		StringBuilder sb=new StringBuilder();
		for(char c:ch) {
			if(Character.isDigit(c)) {
				sb.append(c);
			}
		}
		
		System.out.println(sb.toString());
		}

}
