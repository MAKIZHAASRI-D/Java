package practice;

import java.util.Scanner;

public class classification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		char c = sc.nextLine().charAt(0);
		if((c >= 65 && c<=90) || (c >=97 && c <=122) ){
			System.out.println("Alphabet");
		}
		else if (c>= 43 && c<=57) {
			System.out.println("Digit");
		}
		else if (c==32) {
			System.out.println("Blank Space");
		}
		else {
			System.out.println("Special Character");
		}
		sc.close();

	}

}
