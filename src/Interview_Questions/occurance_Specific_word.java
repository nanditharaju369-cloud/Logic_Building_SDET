package Interview_Questions;

public class occurance_Specific_word {

	public static void main(String[] args) {
		String str=" man is not a man of which  aman ";
		String[] words=str.split(" ");
		int count=0;
		for (String word : words) {
			if(word.equals("man")) {
				count++;
			}

		}

		System.out.println("The count of man is:" +count);

	}

}
