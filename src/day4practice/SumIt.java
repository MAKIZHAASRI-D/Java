package day4practice;

import java.util.*;
import java.lang.*;
import java.io.*;

class SumIt
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for(int i = 0 ; i<t ;i++){
		    int f= sc.nextInt();
		    int s = sc.nextInt();
		    int th = sc.nextInt();
		    int res = f+s;
		    if(res == th){
		        System.out.println("YES");
		    }
		    else{
		        System.out.println("NO");
		    }
		}
		sc.close();

	}
}
