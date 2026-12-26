package day1practice;
import java.util.Scanner;

public class Currency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        int fh = amount / 500;
        amount = amount % 500;
        int th = amount / 200;
        amount = amount % 200;
        int h = amount / 100;
        amount = amount % 100;
        int f = amount / 50;
        amount = amount % 50;
        int t = amount / 20;
        amount = amount % 20;
        int tn = amount / 10;
        amount = amount % 10;

        System.out.println("500: " + fh);
        System.out.println("200: " + th);
        System.out.println("100: " + h);
        System.out.println("50: " + f);
        System.out.println("20: " + t);
        System.out.println("10: " + tn);
        sc.close();

	}

}
