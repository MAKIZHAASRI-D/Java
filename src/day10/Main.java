package day10;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO Auto-generated method stub
		Students std = new Students();
		std.name = "Alice";
		std.rollNo=12;
		std.age = 20;
		std.department = "CSE";
		std.marks = new int[] {60,50,30};
		
		std.display();
		
		//Arrays of object
		
		Students[] stu1 = new Students[5];
		for(int i =0 ;i<5;i++) {
			stu1[i] = new Students();
			stu1[i].name = sc.nextLine();
			stu1[i].rollNo = sc.nextInt();
			stu1[i].age = sc.nextInt();
			sc.nextLine();
			stu1[i].department = sc.nextLine();
		}
		
		for(int i = 0;i<5;i++) {
			stu1[i].display();
			System.out.println();
		}

	}

}
