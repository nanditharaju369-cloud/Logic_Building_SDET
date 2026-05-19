package Coding_2026;

public class Pair_sum {

	public static void main(String[] args) {
		int[] arr= {4,5,6,2,3,4,1,7,3};
		int target=12;
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]+arr[j]==target) {
					System.out.println(arr[i]+" "+arr[j]);
				}
			}
		}

	}

}
