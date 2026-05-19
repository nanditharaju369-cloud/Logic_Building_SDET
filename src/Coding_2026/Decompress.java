package Coding_2026;

public class Decompress {

	public static void main(String[] args) {
		String str="a3b2c5";
		char c[]=str.toCharArray();
		int num=0;
		for(int i=0;i<str.length();i++) {
			if(Character.isDigit(str.charAt(i))) {
				num=Character.getNumericValue(str.charAt(i));
				char ch=str.charAt(i-1);
				
				for(int j=0;j<num;j++) {
					System.out.print(ch);
				}
				
			}
			
		}
		
	}

}
