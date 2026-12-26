package day6;

import java.util.Scanner;

public class StringManipulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*String s1 = "";
		String s2 = "hihelloappetizer";
		String s3 = new String("hi");
		String s4 = new String("hello");
		
		System.out.println(s1==s4);
		System.out.println(s2==s3);
		System.out.println(s2==s1);
		System.out.println(s1.equals(s3));
		System.out.println(s2.equals(s3));
		
		char[] c = s2.toCharArray();
		for(char i :c) {
			System.out.println(i+" ");
		}
		//String x = new String(c);
		
		int v=0,co=0;
		for(char cx : c) {
			if(cx=='a' || cx=='e' || cx=='i' || cx=='o' || cx=='u' || cx=='A' || cx=='E' || cx=='I' || cx=='O' || cx=='U') {
				v++;
			}else {
				co++;
			}
		}
		System.out.println("Vowel : "+v+" Consonant : "+co);
		int start=0,end=c.length-1;
		for(int i=c.length-1;i>=0;i--) {
			s1+=c[i];
		}
		System.out.println(s1);
		while(start<=end) {
			char temp = c[start];
			c[start] = c[end];
			c[end] = temp;
			start++;end--;
		}
		for(char i :c) {
			System.out.print(i);
		}*/
		Scanner sc = new Scanner(System.in);
		String s1 = sc.nextLine();
		String s2 = sc.nextLine();
		System.out.println(s1.contains(s2));
		sc.nextLine();
		
		String s3 = sc.nextLine();
		char[] c3 = s3.toCharArray();
		
		String s4 = "";
		for(int i = s3.length()-1;i>=0;i--) {
			s4+=c3[i];
		}
		
		if(s3.equals(s4)) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not Palindrome");
		}
		System.out.println(s4);
		
		String s5 = sc.nextLine();
		boolean isPangram = true;
		for(char i ='a';i<='z';i++) {
			if(s5.indexOf(i)==-1) {
				isPangram = false;
				break;
			}
		}
		
		if(isPangram) {
			System.out.println("Pangram");
		}else {
			System.out.println("Not Pangram");
		}
		
		
		sc.close();
		
	}

}
