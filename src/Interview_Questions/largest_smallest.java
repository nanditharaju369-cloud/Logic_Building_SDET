package Interview_Questions;

public class largest_smallest {

	public static void main(String[] args) {
		int[] a={ 3,4,5,2,10};
		int small= a[0];
		int large=a[0];

		for (int element : a) {
		if(element>large)
		{
			large=element;
		}
		if(element<small){
			small=element;
		}
		}

		System.out.println(small);

		System.out.println(large);
	}
	}

