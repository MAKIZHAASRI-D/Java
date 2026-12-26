package day9practice;

public class ValidPalindrome {
	
	public boolean isPalindrome(String s) {
        String s1 = "";
        for(int i = 0;i<s.length();i++){
            if((Character.toLowerCase(s.charAt(i)) >='a' && Character.toLowerCase(s.charAt(i)) <= 'z') || (Character.toLowerCase(s.charAt(i))>='0' && Character.toLowerCase(s.charAt(i))<='9')){
                s1+=Character.toLowerCase(s.charAt(i));
            } 
        }
        String s2 = "";
        for(int i = s1.length()-1;i>=0;i--){
            s2+=s1.charAt(i);
        }
        System.out.println(s1+" "+s2);
        if(s1.equals(s2)){
            return true;
        }
        return false;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
