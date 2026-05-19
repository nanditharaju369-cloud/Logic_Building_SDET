package Coding_2026;

public class String_Compress {

	public static void main(String[] args) {
		System.out.println(compress("aaabbcccc"));

	}

	public static String compress(String str) {

		if (str == null || str == " ") {
			return str;
		}
		int count = 1;
		StringBuilder sb = new StringBuilder();

		for (int i = 1; i < str.length() - 1; i++) {
			if (str.charAt(i) == str.charAt(i - 1)) {//compare current with previous

				count++;//increase count
			} else {
				sb.append(str.charAt(i - 1)).append(count);//when character change append previous char with count
				count = 1;//count reset
			}
		}
		//last char never gets chance to enetr into else block since no char change so we append in last line
		sb.append(str.charAt(str.length() - 1)).append(count);//last char
		return sb.toString();
	}

}
