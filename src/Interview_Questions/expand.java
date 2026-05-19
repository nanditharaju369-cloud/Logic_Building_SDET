package Interview_Questions;

public class expand {

	public static void main(String[] args) {
		String str="aaabbccc";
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

			if(i==str.length()-1) {
				ans=ans+str.charAt(i);
				if(count>1) {
					ans=ans+count;
				}
			}
		}

		System.out.println(ans);

	}

}
