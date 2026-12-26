package day9practice;

public class ReverseString {
	
	public void reverseString(char[] s) {
        int start=0,end=s.length-1;
        while(start<=end){
            char temp = s[start];
            s[start] = s[end];
            s[end] = temp;
            start++;end--;
        }
        
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
