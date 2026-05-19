package Coding_2026;

public class Remove_duplicates_array {

	public static void main(String[] args) {
		int arr[]= {1,5,2,3,2,4,1,5};

		
		for(int i=0;i<arr.length;i++) {
			boolean isdup=false;
			for(int j=0;j<i;j++ ) {
				if(arr[i]==arr[j]) {
					isdup=true;
					break;
				}
			}
			
			if(!isdup) {
				System.out.print(arr[i]);
			}
		}
	}

}
