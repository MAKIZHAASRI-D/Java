package day7practice;
import java.util.Scanner;

public class EmailValidation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String em = sc.nextLine();
		if(em.matches("^[a-zA-Z0-9.+_-]+.@[a-z]+\\.[a-z]{2,}$")) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
		sc.close();
		

	}

}
