package Interview_Questions;

public class count_digits {

	public static void main(String[] args) {
		int num=659876756;
		int count=0;
		while(num!=0) {
			//num=num%10;
			 count++;
			 num=num/10;
			 
		}
		System.out.print(count);
	}

}
