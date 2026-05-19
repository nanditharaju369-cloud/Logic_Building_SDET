package Coding_2026;

public class PrintsDuplicateChar {

	public static void main(String[] args) {
		String str="madamd";
		char ch[]=str.toCharArray();
		int len=ch.length;
		for(int i=0;i<len;i++) {
			for(int j=i+1;j<len;j++) {
				if(ch[i]==ch[j]) {
					System.out.println(ch[i]);
				}
			}
		}
	}

}
