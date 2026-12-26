package day6practice;

import java.util.*;
import java.lang.*;
import java.io.*;

class TitleCase
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int t=sc.nextInt();
		sc.nextLine();
		
		while(t-->0){
		    String s = sc.nextLine();
		    String[] w = s.split(" ");
		    
		    for(int i =0;i<w.length;i++){
		        if(w[i].equals(w[i].toUpperCase())){
		            System.out.print(w[i]);
		        }else{
		            char f = Character.toUpperCase(w[i].charAt(0));
		            String rest = w[i].substring(1).toLowerCase();
		            System.out.print(f+rest);
		        }
		        if(i<w.length-1){
		            System.out.print(" ");
		        }
		    }
		    System.out.println();
		}
		sc.close();

	}
}

