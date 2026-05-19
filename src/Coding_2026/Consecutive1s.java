package Coding_2026;

public class Consecutive1s {

	public static void main(String[] args) {
		int[] str= {1,1,0,0,1,1,1,1,0,1,1,1};
		
		int max=0;
		int count=0;
		
		for(int i=0;i<str.length;i++) {
			if(str[i]==1) {
				count++;
				max=Math.max(max, count);
				
			}
			else {
				count=0;
			}
			
		}
		System.out.println("Max 1s"+max);
		
		

	}

}
