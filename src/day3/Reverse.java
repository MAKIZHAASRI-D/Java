package day3;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int o=n;
		int rev=0;
		while(n>0) {
			int rem = n%10;
			rev = (rev *10) + rem;
			n/=10;
		}
		
		System.out.println("Number : "+o +"\nReverse number : "+rev );
		if(o==rev) {
			System.out.println("True");
		}else {
			System.out.println("False");
		}
		sc.close();

	}

}
