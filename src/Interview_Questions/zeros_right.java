package Interview_Questions;

import java.util.Arrays;

public class zeros_right {

	public static void main(String[] args) {
		int[] a= {4,0,7,6,5,0,0,7};
		  int[] newarray=new int[a.length];

		  int count=0;
		  for(int i:a) {
			  if(i!=0) {
				  newarray[count]=i;
				  count++;
			  }
		  }

		  System.out.println(Arrays.toString(newarray));

			}

		}


