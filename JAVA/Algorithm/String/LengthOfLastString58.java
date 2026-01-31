/*
58. Length of Last Word:-

Given a string s consisting of words and spaces, return the length of the last word in the string.

A word is a maximal substring consisting of non-space characters only.

 

Example 1:

Input: s = "Hello World"
Output: 5
Explanation: The last word is "World" with length 5.
Example 2:

Input: s = "   fly me   to   the moon  "
Output: 4
Explanation: The last word is "moon" with length 4.
Example 3:

Input: s = "luffy is still joyboy"
Output: 6
Explanation: The last word is "joyboy" with length 6
*/


import java.util.*;
public class LengthOfLastString58 {

    
    public static int lengthOfLastWord(String s) {
        int count = 0;
        int i = s.length() - 1;

        // Step 1: Skip trailing spaces
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        // Step 2: Count characters of last word
        while (i >= 0 && s.charAt(i) != ' ') {
            count++;
            i--;
        }

        return count;
    }


    public static void main(String Avi[]){
        Scanner obj =new Scanner(System.in);

        System.err.println("Enter the string : ");
        String str=obj.nextLine();

        int totalNo=lengthOfLastWord(str);

        System.out.println("Length of last word : "+totalNo);


    }

}