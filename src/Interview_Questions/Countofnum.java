package Interview_Questions;

public class Countofnum {

	public static void main(String[] args) {
		int num=6764;
		int last=0;
		int sum=0;
		while(num!=0) {
			last=num%10;
			sum=sum+last;
			num=num/10;
			
		}
		System.out.print(sum);

	}

}
