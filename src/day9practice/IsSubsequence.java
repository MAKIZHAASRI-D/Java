package day9practice;

public class IsSubsequence {
	
	public boolean isSubsequence(String s, String t) {
        int j = 0;
        if(s== null || t== null ){
            return false;
        }
        if(s.isEmpty()){
            return true;
        }
        for(int i=0;i<t.length();i++){
            if(t.charAt(i) == s.charAt(j) && j<s.length()){
                j++;
            }
            if(j==s.length()){
            return true;
        }
        }

        return false;
        
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
