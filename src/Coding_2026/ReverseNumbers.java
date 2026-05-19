package Coding_2026;

public class ReverseNumbers {

	public static void main(String[] args) {
	String num="65435";
	char[] ch=num.toCharArray();
	
	int left=0;
	int right=ch.length-1;
	
	while(left<right) {
		char temo=ch[left];
		ch[left]=ch[right];
		ch[right]=temo;
		left++;
		right--;
				
	}
	
	System.out.println( new String(ch));
	
	}

}
