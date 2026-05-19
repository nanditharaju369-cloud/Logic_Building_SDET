package Coding_2026;

public class Name_Shortener {

	public static void main(String[] args) {
		String name="Jaya prakah rai";
		String[] arr=name.split(" ");
		StringBuilder sb=new StringBuilder();
	

		for(int i=0;i<arr.length-1;i++) {
			sb.append(arr[i].charAt(0));
			sb.append(".");
			
		}
		
		sb.append(arr[arr.length-1]);
		System.out.println(sb.toString());
	}

}
