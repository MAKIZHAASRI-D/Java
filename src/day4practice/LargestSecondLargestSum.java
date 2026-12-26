package day4practice;

import java.util.Scanner;

public class LargestSecondLargestSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            // Your code goes here
            int fmax = Integer.MIN_VALUE;
            int smax = Integer.MIN_VALUE;
            for(int j=0;j<n;j++){
                if(a[j]>fmax){
                    
                    smax=fmax;
                    fmax=a[j];
                }
                if(a[j]<fmax && a[j]>smax){
                    smax = a[j];
                }
                
            }
            System.out.println(fmax + smax);
            scanner.close();
            
        }
    }
}
