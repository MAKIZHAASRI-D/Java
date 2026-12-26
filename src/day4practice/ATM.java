package day4practice;

import java.util.*;
import java.lang.*;
import java.io.*;

class ATM
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		float X = sc.nextFloat();
		float Y = sc.nextFloat();
		if(X>Y){
		    System.out.printf("%.2f%n",Y);
		}else{
		    if(X + 0.50 <= Y && X % 5 == 0){
		        Y=Y-X- 0.5f;
		        System.out.printf("%.2f%n",Y);
		    }else{
		        System.out.printf("%.2f%n",Y);
		    }
		    
		}
		sc.close();

	}
}
