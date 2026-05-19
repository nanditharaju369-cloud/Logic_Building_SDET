package Coding_2026;

public class Reverse1stword {

	public static void main(String[] args) {
		String str = "Hello world from Java";
		StringBuilder sb = new StringBuilder();
		String[] inputarray = str.split(" ");
		String sub = str.substring(inputarray[0].length() + 1);//words after 1st word including space
		String first = inputarray[0];

		for (int i = first.length() - 1; i >= 0; i--) {
			sb.append(first.charAt(i));
		}
		sb.append(" ");
		sb.append(sub);

		System.out.println(sb.toString());

	}

}
