package day5Practice;

import java.util.Scanner;

public class SecondMaxSecondMin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] a = new int[n];
		for(int i = 0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		int fmax = Integer.MIN_VALUE;
		int smax = Integer.MIN_VALUE;
		int fmin = Integer.MAX_VALUE;
		int smin = Integer.MAX_VALUE;
		
		for(int i = 0;i<n;i++) {
			if(fmax < a[i]) {
				smax = fmax ;
				fmax = a[i];
			}
			if(fmax > a[i] && smax<a[i]) {
				smax=a[i];
			}
			
			if(fmin > a[i]) {
				smin = fmin ;
				fmin = a[i];
			}
			if(fmin < a[i] && smin > a[i]) {
				smin=a[i];
			}
		}
		
		System.out.println("Second Max : "+smax+" Second Min : "+smin);
		sc.close();
		

	}

}
