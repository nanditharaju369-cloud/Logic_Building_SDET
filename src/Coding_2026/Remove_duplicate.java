package Coding_2026;

public class Remove_duplicate {

	public static void main(String[] args) {
		int[] a= {1,2,1,4,3,4,3,5,4};
		duplicateremove(a);
		

	}
//	For each element at position i:
//
//		👉 Look LEFT (0 to i-1)
//		👉 If same value found → duplicate
//		👉 If not → print it
	
	public static void duplicateremove(int[] a) {
		for(int i=0;i<a.length;i++) {
			
			boolean isduplicate=false;
			for(int j=0;j<i;j++) {
				
				if(a[i]==a[j]) {
					isduplicate=true;
					break;
				}
			}
			
			if(!isduplicate) {
				System.out.print(a[i]);
			}
		}
	}

}
