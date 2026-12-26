package day6practice;

import java.util.*;
import java.lang.*;
import java.io.*;

class Wordle
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		sc.nextLine();
		
		while(t-->0){
		    String s = sc.nextLine();
		    String g = sc.nextLine();
		    
		    for(int i = 0;i<5;i++){
		        if(s.charAt(i) == g.charAt(i)){
		            System.out.print("G");
		        }else{
		            System.out.print("B");
		        }
		    }
		    System.out.println();
		}
		sc.close();

	}
}
