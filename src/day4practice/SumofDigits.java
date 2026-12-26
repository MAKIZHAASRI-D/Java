package day4practice;

import java.util.*;
import java.lang.*;
import java.io.*;

class SumofDigits
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t>0){
		    int n = sc.nextInt();
		    int sum=0;
		    while(n>0){
		        int rem = n%10;
		        sum+=rem;
		        n/=10;
		    }
		    System.out.println(sum);
		    t--;
		}
		sc.close();

	}
}
