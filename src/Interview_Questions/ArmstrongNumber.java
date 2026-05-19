package Interview_Questions;

public class ArmstrongNumber {

	public static void main(String[] args) {
		int num=1634;
		int temp=num;
		int sum=0;
		int lastBit;


		while(num>0) {
			lastBit=num%10;
			num=num/10;
			sum=sum+lastBit*lastBit*lastBit;
		}

		if(sum==temp) {
			System.out.println("yes");
		}
		else {
			System.out.println("No");
		}

	}

}
