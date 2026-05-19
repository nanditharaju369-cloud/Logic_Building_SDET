package Interview_Questions;

public class String_revsentence {

	public static void main(String[] args) {
	String str="I love saibaba";


String words[]=str.split(" ");
for(int i=words.length-1;i>=0;i--){
    System.out.print(words[i]+" ");
	}

}
}
