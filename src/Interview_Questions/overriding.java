package Interview_Questions;

public class overriding {
	
	public static void main(String args[]) {

	
	int prime=13;
	int count=0;
	if(prime>1)
	{
		for(int i=1;i<=prime;i++) {
			if(prime%i==0) {
				count++;
			}
		}
	}
		
		if(count==2) {
			System.out.println("it is");		
			
		
		}
		
		else {
			System.out.println("no");
		}
		
	
}
}


