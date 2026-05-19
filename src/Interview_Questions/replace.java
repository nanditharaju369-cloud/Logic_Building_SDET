package Interview_Questions;

public class replace {

	public static void main(String[] args) {
		String str="na nditha";
				String name="";

				for(int i=0;i<str.length();i++){
				if(!Character.isWhitespace(str.charAt(i))){
				name=name+str.charAt(i);
				}
				}
				System.out.print(name);

	}

}
