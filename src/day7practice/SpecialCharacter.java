package day7practice;
import java.util.*;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class SpecialCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		Pattern p = Pattern.compile("[^a-zA-Z0-9\\s]");
		Matcher m = p.matcher(s);
		int count = 0;
		while(m.find()) {
			count++;
		}
		System.out.println(count);
		sc.close();
		

	}

}
