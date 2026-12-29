package day10practice;


import java.util.Scanner;

class Student {
    int studentId;
    String name;
    String department;
    int marks;

    Student(int studentId, String name, String department, int marks) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    void display() {
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Department : " + department);
        System.out.println("Marks      : " + marks);
    }
}

public class MiniProject {

    static Student[] students = new Student[100];
    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    
    static void addStudent() {

        if (count == students.length) {
            System.out.println("Student array is full!");
            return;
        }

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < count; i++) {
            if (students[i].studentId == id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Enter between 0 and 100.");
            return;
        }

        students[count] = new Student(id, name, department, marks);
        count++;

        System.out.println("Student added successfully!");
    }

    static void displayStudents() {

        if (count == 0) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n--- All Student Details ---");

        for (int i = 0; i < count; i++) {
            students[i].display();
        }
    }

    static void searchStudent() {

        System.out.print("Enter Student ID to search: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {

            if (students[i].studentId == id) {
                System.out.println("Student Found!");
                students[i].display();
                return;
            }
        }

        System.out.println("Student not found.");
    }


    static void updateMarks() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {

            if (students[i].studentId == id) {

                System.out.print("Enter New Marks: ");
                int marks = sc.nextInt();

                if (marks >= 0 && marks <= 100) {
                    students[i].marks = marks;
                    System.out.println("Marks updated successfully!");
                } else {
                    System.out.println("Invalid marks! Enter between 0 and 100.");
                }

                return;
            }
        }

        System.out.println("Student not found.");
    }

    static void findTopper() {

        if (count == 0) {
            System.out.println("No student records available.");
            return;
        }

        Student topper = students[0];

        for (int i = 1; i < count; i++) {

            if (students[i].marks > topper.marks) {
                topper = students[i];
            }
        }

        System.out.println("\n--- Topper Details ---");
        topper.display();
    }

    static void displayPassedStudents() {

        if (count == 0) {
            System.out.println("No student records available.");
            return;
        }

        boolean found = false;

        System.out.println("\n--- Passed Students ---");

        for (int i = 0; i < count; i++) {

            if (students[i].marks >= 40) {
                students[i].display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students have passed.");
        }
    }

    // Main Method
    public static void main(String[] args) {

        int choice;
        System.out.println("\n===== STUDENT RECORD MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Marks");
        System.out.println("5. Find Topper");
        System.out.println("6. Display Passed Students");
        System.out.println("7. Exit");

        do {
            

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateMarks();
                    break;

                case 5:
                    findTopper();
                    break;

                case 6:
                    displayPassedStudents();
                    break;

                case 7:
                    System.out.println("Exiting Student Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}



