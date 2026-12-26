package day1practice;

import java.util.Scanner;
class SalaryCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float b_salary = sc.nextFloat();
        float hra = (b_salary * 20) / 100;
        float da = (b_salary * 10) / 100;
        float gross_salary = b_salary + hra + da;
        System.out.println("Gross Salary: " + gross_salary);
        sc.close();
    }
}