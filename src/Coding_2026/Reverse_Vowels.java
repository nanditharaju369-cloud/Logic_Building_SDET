package Coding_2026;

public class Reverse_Vowels {

	public static void main(String[] args) {
		String str="hello";
	char[] ch=	str.toCharArray();
	int left=0;
	int right=ch.length-1;
	char temp=' ';
	
	while(left<right) {
	
	if(!(ch[left]=='a'||ch[left]=='e'||ch[left]=='i'||ch[left]=='o'||ch[left]=='u')) {
		left++;
		
		
	}
	
	if(!(ch[right]=='a'||ch[right]=='e'||ch[right]=='i'||ch[right]=='o'||ch[right]=='u')) {
		right--;
		
	}
	
	else {
		temp=ch[left];
		ch[left]=ch[right];
		ch[right]=temp;
		left++;
		right--;
	}
	
	}
	System.out.println(new String(ch));
}
}
