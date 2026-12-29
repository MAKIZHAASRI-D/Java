package day10;

import java.util.Arrays;

public class Students {
	
	
	String name;
	int rollNo;
	int age;
	String department;
	int[] marks;
	
	Students(){
		this("Bala",105,30,"AIML");
		name= "Ramya";
		age = 20;
		rollNo=104;
		department = "IT";
	}
	Students(String name, int age , int rollno,String department){
		this.name = name;
		this.age=age;
		this.rollNo=rollno;
		this.department=department;
	}
	
	Students(Students std){
		this.name = std.name;
		this.age=std.age;
		this.rollNo = std.rollNo;
		this.department = std.department;
	}
	
	void display() {
		System.out.println("Student Name : "+ name);
		System.out.println("Roll No : "+rollNo);
		System.out.println("Age : "+age);
		System.out.println("Department : "+department);
		System.out.println("Marks : "+Arrays.toString(marks));
		}

}
