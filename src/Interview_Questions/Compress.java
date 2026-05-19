package Interview_Questions;

public class Compress {

	public static void main(String[] args) {
		String str="a2b3c4";
		for(int i=0;i<str.length();i++){
			if(Character.isAlphabetic(str.charAt(i))) {
				System.out.print(str.charAt(i));
			}
			else {
				int e=Character.getNumericValue(str.charAt(i));
				for(int k=0;k<e;k++) {
					System.out.print(str.charAt(i-1));
				}
			}
		}

	}

}
