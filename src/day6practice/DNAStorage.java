package day6practice;

import java.util.Scanner;

public class DNAStorage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            // Your code goes here
            char[] w = s.toCharArray();
            
            for(int i=0;i<n;i+=2){
                String s1 =s.substring(i,i+2);
                if(s1.equals("00")){
                    System.out.print("A");
                }
                if(s1.equals("01")){
                    System.out.print("T");
                }
                if(s1.equals("10")){
                    System.out.print("C");
                }
                if(s1.equals("11")){
                    System.out.print("G");
                }
            }
            System.out.println();
        }
    }
}
