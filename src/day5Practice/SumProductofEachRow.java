package day5Practice;

import java.util.Scanner;

public class SumProductofEachRow {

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
		
		for(int i = 0;i<n;i++) {
			int sum = 0,product = 1;
			for(int j=0;j<m;j++) {
				sum+=a[i][j];
				product *= a[i][j];
			}
			System.out.println("Sum : "+sum+" Product : "+product);
		}
		sc.close();

	}

}
