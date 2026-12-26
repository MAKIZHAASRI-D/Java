package day7practice;

import java.util.Scanner;

public class OnlyAlphabets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s = sc.nextLine();
		if(s.matches("^[a-zA-Z]+$")) {
			System.out.println("Contain only Alphabet");
		}else {
			System.out.println("Does not contain Alphabet only");
		}
		sc.close();

	}

}
