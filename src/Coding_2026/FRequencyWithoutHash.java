package Coding_2026;

public class FRequencyWithoutHash {

	public static void main(String[] args) {
		String inp="yu75*^*Hbb5";
		
		char ch[]=inp.toCharArray();
		int[] freq=new int[256];
		
		for(int i=0;i<ch.length;i++) {
			freq[inp.charAt(i)]++;//freq[97]++==> 
			
		}
		
		for(int i=0;i<256;i++) {
			if(freq[i]>0) {
				System.out.println((char)i+ " "+ freq[i]);
			}
		}

	}

}
