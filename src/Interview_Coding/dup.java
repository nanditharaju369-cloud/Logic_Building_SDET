package Interview_Coding;


import java.util.HashMap;

public class dup {

	public static void main(String[] args) {
		  String str="banglore is a big city and banglore  is a beautiful city";
	       String arr[]=str.split(" ");
	       HashMap<String,Integer> map =new HashMap<>();
	       for(String s:arr){
	           map.put(s,map.getOrDefault(s,0)+1);
	       }
	       
	       for(java.util.Map.Entry<String, Integer> res:map.entrySet()){
	           if(res.getValue()>1){
	               System.out.println(res.getKey());
	           }
	       }

	}

}
