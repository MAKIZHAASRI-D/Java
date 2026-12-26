package day5;

import java.util.Scanner;

public class SearchTarget {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] a=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		int t = sc.nextInt();
		boolean found= false;
		int index = -1;
		int position = -1;
		
		for(int i =0;i<n;i++) {
			if(a[i]==t) {
				found = true;
				index=i;
				position = i+1;
				break;
			}
			
		}
		if(found) {
			System.out.println("index : "+ index +" position : "+ position);
		}else {
			System.out.println("Not Found");
		}
		sc.close();
			

	}

}
