package day7practice;
import java.util.Scanner;

public class MobileNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		if(s.matches("^[6-9]\\d{9}$")) {
			System.out.println("Valid");
		}else {
			System.out.println("Not Valid");
		}
		sc.close();

	}

}
