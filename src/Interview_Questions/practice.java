package Interview_Questions;

public class practice {

	//str  aabbccdddd
	public static String compresst(String str) {

		String ans="";
		int count=0;
		char ch=str.charAt(0);
		for(int i=0;i<str.length();i++){
			if(str.charAt(i)==ch) {
				count++;
			}

			else {
				ans=ans+ch;
				ans=ans+count;
				count=1;
			}
			ch=str.charAt(i);

			//to handle last character

			if(i==str.length()-1){// if there is a characerc at last index

				ans=ans+str.charAt(i);
				if(count>1) {
					ans=ans+count;


		}
	}
		}

		return ans;

	}

	public static void main(String[] args) {
		System.out.println(compresst("aaabbccggttyyuu"));
	}

}
