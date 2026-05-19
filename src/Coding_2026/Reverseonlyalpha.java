package Coding_2026;

public class Reverseonlyalpha {

	public static void main(String[] args) {
	String str="456dr45gfr";
	
	char ch[]=str.toCharArray();
	int left=0;
	int right=ch.length-1;
	
	while(left<right) {
		
		if(!Character.isAlphabetic(ch[left])) {
			left++;
		}
		else if(!Character.isAlphabetic(ch[right])) {
			right--;
		}
		
		
		else {
			
			char temp=ch[left];
			ch[left]=ch[right];
			ch[right]=temp;
			left++;
			right--;
		}
		
	}
	
	System.out.println(new String(ch));

	}

}
