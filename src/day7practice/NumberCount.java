package day7practice;

import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class NumberCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		Pattern p = Pattern.compile("\\d");
		Matcher m = p.matcher(s);
		int count =0;
		while(m.find()) {
			count++;
		}
		System.out.println(count);
		sc.close();

	}

}
