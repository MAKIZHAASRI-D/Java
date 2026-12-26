package day6;

import java.util.Scanner;

public class SpiralMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int  n = sc.nextInt();
		int m = sc.nextInt();
		int[][] a = new int[n][m];
		
		for(int i = 0;i<n;i++) {
			for(int j = 0;j<m;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		
		int l = 0,r=n-1,t=0,b=m-1;
		while(l<=r && t<=b) {
			for(int i =l;i<=r;i++) {
				System.out.print(a[t][i]+" ");
			}
			t++;
			for(int i=t;i<=b;i++) {
				System.out.print(a[i][r]+" ");
			}
			r--;
			if(l<=r) {
				for(int i=r;i>=l;i--) {
					System.out.print(a[b][i]+" ");
				}
				b--;
			}
			if(t<=b) {
				for(int i=b;i>=t;i--) {
					System.out.print(a[i][l]+" ");
					l++;
				}
			}
		}
		sc.close();

	}

}
