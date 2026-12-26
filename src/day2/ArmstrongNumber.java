package day2;
import java.lang.Math;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int o = n;
		int temp=n;
		
		int count =0;
		while(n>0) {
			count++;
			n/=10;
		}
		int sum = 0;
		
		while(temp>0) {
			int rem = temp%10;
			sum += (int)Math.pow(rem, count);
			temp/=10;
			//System.out.print(sum +" ");
		}
		if(o == sum) {
			System.out.println("True");
		}else {
			System.out.println("False");
		}
		
		sc.close();
		

	}

}
