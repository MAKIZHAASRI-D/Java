package day6practice;

import java.util.Scanner;
import java.util.*;

class HaySckNeedle {
    static public int strStr(String haystack, String needle) {
        int hLen = haystack.length();
        int nLen = needle.length();
        for (int i = 0; i <= hLen - nLen; i++) {
            int j = 0;
            while (j < nLen && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }
            if (j == nLen) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	String s1 = sc.nextLine();
    	String s2 = sc.nextLine();
    	int res = strStr(s1,s2);
    	System.out.println(res);
    	sc.close();
    }
}
