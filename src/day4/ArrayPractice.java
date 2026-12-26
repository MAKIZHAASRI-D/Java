package day4;

import java.util.Scanner;

public class ArrayPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//int[] a = new int[] {1,2};
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] a = new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+ " ");
		}
		System.out.println();
		for(int i:a) {
			System.out.print(i+" ");
		}
		sc.close();

	}

}
