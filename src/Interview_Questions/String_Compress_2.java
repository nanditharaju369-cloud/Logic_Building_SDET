package Interview_Questions;

public class String_Compress_2 {




	public static void ulta(String str) {

		for(int i=0;i<str.length();i++) {

			if(Character.isAlphabetic(str.charAt(i))) {
				System.out.print(str.charAt(i));
			}
			else {
				int x=(Character.getNumericValue(str.charAt(i))) ;
					for(int j=0;j<x;j++) {
						System.out.print(str.charAt(i-1));

				}
			}
		}

	}
	public static void main(String[] args) {
		ulta("a2b4");

	}

}
