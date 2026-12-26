package day7practice;
import java.util.*;

public class OnlyNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		if(s.matches("^[0-9]+$")) {
			System.out.println("Contain only numbers");
		}else {
			System.out.println("Does not contain Numbers only");
		}
		sc.close();

	}

}
