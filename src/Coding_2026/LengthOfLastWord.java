package Coding_2026;

public class LengthOfLastWord {

	public static void main(String[] args) {
		String str=" I love My sai baba  ";
String[] arr=str.split(" ");
StringBuilder sb=new StringBuilder();
String last=arr[arr.length-1];
int count=0;

for(int i=0;i<last.length();i++) {
	count++;
	System.out.println(last.charAt(i));
}

System.out.println(count);

	}

}
