package Interview_Questions;

public class special {

	public static void main(String[] args) {
		String junk="$%&%(%(123123(%(*adasdas";
String a=junk.replaceAll("[^a-zA-Z0-9]", "");
System.out.print(a);
	}

}
