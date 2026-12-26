package day5;
import java.util.Scanner;

public class Sorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		int[] a = new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		/*
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(a[i]>a[j]) {
					int temp = a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		for(int x : a){
			System.out.print(x +" ");
		}
		System.out.println();
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(a[i]<a[j]) {
					int temp = a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		for(int x : a){
			System.out.print(x +" ");
		}
		
		System.out.println();
		*/
		/*
		for(int k=0;k<n;k++) {
			boolean flag = true;
			for(int j=k+1;j<n;j++) {
				if(a[k]==a[j]) {
					flag = false;
					break;
				}
			}
			if(flag) {
				System.out.print(a[k]+" ");
			}
		}
		*/
		
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(a[i]==a[j] && a[j]!= -1) {
					a[j]=-1;
				}
			}
		}
		for(int i = 0;i<n;i++) {
			if(a[i]!=-1) {
				System.out.print(a[i]+" ");
			}
		}
		
		
		sc.close();

	}

}
/*i=0
j=1 3 21 0 43 12
j=2 0 21 3 43 12
j=3 0 21 3 43 12 
j=4 0 21 3 43 12 
i=1
j=2 0 3 21 43 12 
j=3 0 3 21 43 12 
j=4 0 3 21 43 12 
i=2
j=3 0 3 21 43 12
j=4 0 3 12 43 21
i=3
j=4 0 3 12 21 43 */
