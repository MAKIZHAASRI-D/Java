package day2;

import java.util.Scanner;

public class NumberScrunching {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum=0;
		int product = 1;
		while(n>0) {
			int rem = n%10;			
			sum+= rem;
			product *=rem;
			n/=10;
		}
		System.out.println("Sum : "+sum);
		System.out.println("Product : " + product);
		// TODO Auto-generated method stub
		sc.close();

	}

}
