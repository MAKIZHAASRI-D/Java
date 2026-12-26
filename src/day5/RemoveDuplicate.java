package day5;

import java.util.Scanner;

public class RemoveDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		int[] a = new int[n];
		
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		if(n>=1)
			System.out.print(a[0]+" ");
		for(int i=1;i<n;i++) {
			if(i==n-1 && a[i-1]!= a[i]) {
				System.out.print(a[i]+" ");
				continue;
			}
			if(a[i]!=a[i-1]) {
				System.out.print(a[i]+" ");
			}
			
		}
		System.out.println();
		int q=0,c=0;
		while(q<n) {
			int cur = a[q];
			a[c++] = a[q];
			
			while(q<n && cur==a[q]) {
				q++;
			}
		}
		for(int j=0;j<c;j++) {
			System.out.print(a[j]+" ");
		}
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(a[i]==a[j] && a[j]!= -1) {
					a[j]=-1;
				}
			}
		}
		for(int i = 0;i<n;i++) {
			if(a[i]!=-1) {
				System.out.print(a[i]+" ");
			}
		}
		
		sc.close();

	}

}
