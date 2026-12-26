package day4practice;

import java.util.Scanner;

public class CompressVideo {
    public static void main(String[] args) {
        // Write your code here
        Scanner sc  =new Scanner(System.in);
        int T = sc.nextInt();
        for(int i=0;i<T;i++){
            int N = sc.nextInt();
            int[] A = new int[N];
            for(int k = 0 ;k< N;k++){
                A[k] = sc.nextInt();
            }
            if(N==1){
                System.out.println(1);
                continue;
            }
            if(N==2){
                if(A[0]==A[1]){
                    System.out.println(1);
                }else{
                    System.out.println(2);
                }
                continue;
            }
            int count=1;
            
            for(int j=1;j<N;j++){
                if(A[j]!=A[j-1]){
                    count++;
                    
                }
                
                
            }
            System.out.println(count);
        }
        sc.close();
        
    }
}