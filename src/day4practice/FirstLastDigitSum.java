package day4practice;

import java.util.*;
import java.lang.*;
import java.io.*;

class FirstLastDigitSum
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t>0){
		    int n = sc.nextInt();
		    int o = n;
		    int count =0;
		    while(n>0){
		        count++;
		        n/=10;
		    }
		    int oc = count;
		    int sum = 0;
		    while(o>0){
		        if(oc == count){
		            int rem = o % 10;
		            sum+=rem;
		        }
		        if(count==1){
		            int rem = o%10;
		            sum+=rem;
		        }
		        o/=10;
		        count--;
		    }
		    t--;
		    System.out.println(sum);
		}
		sc.close();


	}
}
