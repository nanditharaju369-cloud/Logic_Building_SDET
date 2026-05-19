package Interview_Questions;

public class replacenthchar_string {

	public static void main(String[] args) {

		replace("nanditha");

	}

	public static void replace(String str) {

		int index=1;
		char replcechar='p';
		String str1=str.substring(0,index);
		String str2=str.substring(index+1);
		System.out.println(str1+replcechar+str2);

	}

}
