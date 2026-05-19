package Coding_2026;

import java.util.ArrayList;
import java.util.List;

public class First_LastOccurence {

	public static void main(String[] args) {
	String str="ramayanaa";
	char t='a';
List<Integer> ls=new ArrayList<Integer>();
char ch[]=str.toCharArray();
for(int i=0;i<ch.length;i++){
	if(str.charAt(i)==t) {
		ls.add(i);//storing index
	}
}

System.out.println(ls.get(0));
System.out.println(ls.get(ls.size()-1));


	}

}
