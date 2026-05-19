package Interview_Questions;

import java.util.Random;

public class Random_String {

	public static void main(String[] args) {
	String Alpha="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	StringBuilder sb=new StringBuilder();
	int length=Alpha.length();
	int user=5;
	Random rd=new Random();

	for(int i=0;i<user;i++) {
		int o=rd.nextInt(length);
		sb.append(Alpha.charAt(o));

	}

	System.out.print(sb.toString());


	}

}
