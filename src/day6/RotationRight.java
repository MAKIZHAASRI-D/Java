package day6;

import java.util.Scanner;

public class RotationRight {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] a = new int[n];
		for(int i = 0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		int k = sc.nextInt();
		while(k>0) {
			int f = a[n-1];
			for(int i = n-1;i>0;i--) {
				a[i]=a[i-1];
			}
			a[0]=f;
			k--;
			
		}
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
		sc.close();

	}

}
