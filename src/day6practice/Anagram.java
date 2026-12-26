package day6practice;
import java.util.*;
public class Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		    // write code here...
		Scanner sc = new Scanner(System.in);
		boolean isAnagram = true;
		String s = sc.nextLine();
		String t = sc.nextLine();
		    if (s.length() != t.length()) {
		    	isAnagram = false;
		        
		    }
		    int[] freq = new int[26];
		    for (int i = 0; i < s.length(); i++) {
		        freq[s.charAt(i) - 'a']++;
		        freq[t.charAt(i) - 'a']--;
		        
		    }
		    for (int count : freq) {
		        if (count != 0) {
		        	isAnagram = false;
		            
		        }
		        
		    }
		    if(isAnagram) {
		    	System.out.println("True");
		    }else {
		    	System.out.println("False");
		    }
		    sc.close();
		    


	}

}
