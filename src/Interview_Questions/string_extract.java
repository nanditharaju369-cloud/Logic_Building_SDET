package Interview_Questions;

public class string_extract {

	public static void main(String[] args) {
		String str="javalearning2024";
		String le="";
		for(int i=0;i<str.length();i++) {

			if(Character.isDigit(str.charAt(i))) {
				le=le+str.charAt(i);

			}
		}

		System.out.println(le);
	}

}
