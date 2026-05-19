package Interview_Questions;

public class DuplicateChar_String {

	public static void main(String[] args) {
		dupchar("madam");

	}
public static void dupchar(String str) {

	char chararray[]=str.toCharArray();
	int len=chararray.length;
			for(int i=0;i<len;i++) {
		       for(int j=i+1;j<len;j++) {
			if(chararray[i]==chararray[j]) {
				System.out.println("Duplicate char is:"+chararray[i]);
				
			}
		}
	}
}
}
