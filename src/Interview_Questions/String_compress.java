package Interview_Questions;

public class String_compress {

	//str= aaabbccdddd

	public static String compress(String str) {

		String ans="";
		int count=0;
		char ch=str.charAt(0);
		for(int i=0;i<str.length();i++) {

			if(str.charAt(i)==ch) {
				count++;
			}
			else {
				ans=ans+ch;
				ans=ans+count;
				count=1;

			}
			ch=str.charAt(i);
			//when character is at last index which is repeated to handle
			if(i==str.length()-1){

				ans=ans+str.charAt(i);
				if(count>1) {
					ans=ans+count;

				}
			}
		}
		return ans;
	}

	public static void main(String[] args) {

		System.out.println(compress("aaabbddffaa"));

	}

}
