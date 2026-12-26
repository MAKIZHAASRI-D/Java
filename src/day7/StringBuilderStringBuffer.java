package day7;

public class StringBuilderStringBuffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuilder s = new StringBuilder("hello");
		System.out.println(s.append("world"));
		System.out.println(s.insert(5," "));
		s.setCharAt(0, 'H');
		System.out.println(s);
		System.out.println(s.reverse());
		System.out.println(s.replace(0, 4, "HELL"));
		
		System.out.println();
		
		String s2 = "hello world";
		
		
		StringBuffer s1 = new StringBuffer(s2); //string to string buffer
		System.out.println(s1.append("world"));
		System.out.println(s1.insert(11," "));
		s1.setCharAt(0, 'H');
		System.out.println(s1);
		System.out.println(s1.reverse());
		System.out.println(s1.replace(0, 4, "HELL"));
		
		s2 = s.toString();//STRING BUFFER TO STRING LITERAL
	}

}
