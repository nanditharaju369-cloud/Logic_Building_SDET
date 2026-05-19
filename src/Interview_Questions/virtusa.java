package Interview_Questions;

public class virtusa {

	public static void main(String[] args) {
		 String str=" My name is Nanditha";
	        String str1=" ";
	        String[] word=str.split(" "); //[my, name]
	        for(String word1:word){
	        	String wrd="";
	            for(int i=word1.length()-1;i>=0;i--){

	            	wrd=wrd+word1.charAt(i);
	            }
	            str1=str1+wrd+ " ";


	    }

	        System.out.println(str1);
	}
}


