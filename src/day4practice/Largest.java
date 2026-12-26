package day4practice;

import java.util.*;
import java.lang.*;
import java.io.*;

class Largest
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		//System.out.println(T);
		 while(T >0){
		     int N = sc.nextInt();
		     int[] A = new int[N];
		     for(int j=0;j<N;j++){
		         A[j]=sc.nextInt();
		     }
		     int max = A[0];
		     
		     for(int i=0;i<N;i++){
		         if(A[i]>max){
		             max = A[i];
		             //System.out.println(A[i]+" "+max);
		         }
		     }
		     System.out.println(max);
		     T--;
		 }
		 sc.close();

	}
}
