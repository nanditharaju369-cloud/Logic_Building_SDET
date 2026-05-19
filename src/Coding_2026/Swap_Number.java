package Coding_2026;

public class Swap_Number {

	public static void main(String[] args) {
		int a = 30;
		int b = 50;

		a = a + b;// 80
		b = a - b;// 30
		a = a - b;

//		a=a^b;//80
//		b=a^b;//30
//		a=a^b;

		System.out.println(a);
		System.out.println(b);
	}

}
