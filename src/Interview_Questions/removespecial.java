package Interview_Questions;

public class removespecial {

	public static void main(String[] args) {
		String s="%#%$^ Nanditha 3454";
		s=s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s +""  );


	}

}
