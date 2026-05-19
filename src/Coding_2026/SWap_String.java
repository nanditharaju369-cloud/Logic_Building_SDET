package Coding_2026;

public class SWap_String {

	public static void main(String[] args) {
	String a="sai";
	String b="baba";
	a=a+b;
	b=a.substring(0,a.length()-b.length());//0,3
	a=a.substring(b.length());
	
	System.out.println(a);
	System.out.println(b);
	
	}

}
