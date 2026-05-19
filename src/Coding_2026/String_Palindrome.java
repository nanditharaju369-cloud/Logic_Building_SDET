package Coding_2026;

public class String_Palindrome {

	public static void main(String[] args) {
		String str="madam";
		
		StringBuilder sb=new StringBuilder();
		for(int i=str.length()-1;i>=0;i--) {
			sb.append(str.charAt(i));
		}
		
		if(str.equals(sb.toString())) {
			System.out.println("It's palindrome");
		}
		
		else
		{
			System.out.println("it's not palindrome");
		}
		
	}

}
