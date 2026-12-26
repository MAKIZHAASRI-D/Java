package day7;
import java.util.regex.*;

public class Regex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Pattern p = Pattern.compile("[0-9]+");
		Matcher m = p.matcher("text123");
		while(m.find()) {
			System.out.println(m.group());
		}
		Pattern s = Pattern.compile("[a-zA-Z]+");
		Matcher q = s.matcher("text123test");
		while(q.find()) {
			System.out.println(q.group());
		}
		Pattern a = Pattern.compile("[a-zA-Z]+");
		Matcher x = a.matcher("text123test");
		while(x.find()) {
			System.out.println(x.group());
		}
		
		Pattern w = Pattern.compile("[0-9]+");
		Matcher e = w.matcher("text123");
		while(e.find()) {
			System.out.println(e.group());
		}
		
		String t = "90897856450";
		if(t.matches("^[6-9]\\d{9}$")) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
		
		String em = "alice@gmail.com";
		if(em.matches("^[a-zA-Z0-9.+_-]+.@[a-z]+\\.[a-z]{2,}$")) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
		
		String password = "Alice@123";
		if(password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%]).{8,}$")) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
		//^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%]).{8,}$
			

	}

}
