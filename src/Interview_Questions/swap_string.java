package Interview_Questions;

public class swap_string {
// SUBSTRINGGGGG
	public static void main(String[] args) {
	String a="sai";
	String b="baba";
	a=a+b;
	b=a.substring(0,a.length()-b.length());
	a=a.substring(b.length());


	System.out.println(a);
	System.out.println(b);


	}

}
