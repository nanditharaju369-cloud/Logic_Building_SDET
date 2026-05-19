package Interview_Questions;

public class String_wordrev {

	public static void main(String[] args) {
		String str="i love java";
		String[] arr=str.split("");
		int len=arr.length;
		String word="";
		for(int i=len-1;i>=0;i--) {
			word=word+arr[i];



		}

		System.out.println(word);
	}

}
