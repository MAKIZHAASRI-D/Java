package day4practice;

import java.util.Scanner;

public class ElementSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method 
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] a = new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		int x = sc.nextInt();
		boolean found = false;
		for(int i=0;i<n;i++){
            if(a[i]==x)
            found = true;
        }
        if(found) {
        	System.out.println("Yes");
        }else {
        	System.out.println("No");
        }
        sc.close();
	}

}
