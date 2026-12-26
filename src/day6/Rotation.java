package day6;

import java.util.Scanner;

public class Rotation {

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
			int f = a[0];
			for(int i = 0;i<n-1;i++) {
				a[i]=a[i+1];
			}
			a[n-1]=f;
			k--;
			
		}
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
		sc.close();

	}

}
