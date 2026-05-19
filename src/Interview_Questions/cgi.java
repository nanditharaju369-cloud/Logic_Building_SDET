package Interview_Questions;

public class cgi {

	public static void main(String[] args) {
		 String str="JAVA";
		 int add=0;
	     char[] chararray=str.toCharArray(); //['j', 'a']
	     for(char c:chararray){
	         System.out.println((int)c);

	         add=add+c;
		  
	}

	     System.out.println(add);
}
}


