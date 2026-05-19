package Coding_2026;

public class String_expand {

	public static void main(String[] args) {
		System.out.println(expand("a2b4"));

	}

	public static String expand(String str) {

		StringBuilder sb = new StringBuilder();

		for (int i = 0; i < str.length(); i++) {

			if (Character.isAlphabetic(str.charAt(i))) {

				int count = Character.getNumericValue(str.charAt(i + 1));

				for (int j = 0; j < count; j++) {
					sb.append(str.charAt(i));
				}

				i++; // skip digit
			}
		}

		return sb.toString();
	}
}