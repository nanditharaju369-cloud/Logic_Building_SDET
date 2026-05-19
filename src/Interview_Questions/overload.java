package Interview_Questions;

public class overload {

	
	
	

	public void addi(int a, int b) {
		 
		 System.out.print(a+b);
	 }
	
	public void addi(String a, int b) {
	System.out.print(a+b);
	}
	public static void main(String[] args) {
	 
		
		overload od=new overload();
		od.addi(4, 6);
	}

}
