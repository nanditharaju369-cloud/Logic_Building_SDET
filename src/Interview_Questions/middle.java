
package Interview_Questions;

import java.util.Arrays;

public class middle {
    public static void main(String[] args) {
        String input = "birlasoft limited bengalurud";
        String[] in=input.split(" ");
        for(String og:in) {
        
        int length = og.length();
        //System.out.print(length);
      // Edge case for empty string
        
        char[] chars = og.toCharArray();
        
        if (length % 2 == 0) {
            // If length is even, make the middle two characters uppercase
            int mid1 = length / 2 - 1;
            int mid2 = length / 2;
            chars[mid1] = Character.toUpperCase(chars[mid1]);
            chars[mid2] = Character.toUpperCase(chars[mid2]);
        } else {
            // If length is odd, make the middle character uppercase
            int mid = length / 2;
            chars[mid] = Character.toUpperCase(chars[mid]);
        }
        
        System.out.print(chars);
        }
        
        
    }
}