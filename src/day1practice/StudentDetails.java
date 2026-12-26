package day1practice;

import java.util.Scanner;
class StudentDetails{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String rollno = sc.nextLine();
        int age = sc.nextInt();
        String gender = sc.next();
        sc.nextLine();
        float percentage = sc.nextFloat();
        char grade = sc.next().charAt(0);
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollno);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Percentage: " + percentage+ " %");
        System.out.println("Grade: " + grade);
        sc.close();

    }
}
