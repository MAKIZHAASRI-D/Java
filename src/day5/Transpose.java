package day5;

import java.util.Scanner;

public class Transpose {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		int[][] a=new int[n][m];
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		for(int j=0;j<m;j++) {
			for(int i = 0;i<n;i++) {
				System.out.print(a[i][j]);
			}
			System.out.println();
		}
		int[][] b = new int[m][n];
		for(int i = 0;i<m;i++) {
			for(int j = 0;j<n;j++) {
				b[i][j]=a[j][i];
			}
		}
			
			
		for(int[] row : b) {
			for(int x : row) {
				System.out.print(x+" ");
			}
			System.out.println();
		}
		sc.close();

	}

}
