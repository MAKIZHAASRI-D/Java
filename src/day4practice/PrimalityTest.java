package day4practice;

import java.util.*;
import java.lang.*;
import java.io.*;

class PrimalityTest
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t>0){
		    int n = sc.nextInt();
		    
		    //boolean res =true;
		    int count = 0;
			for(int j=1;j<=n;j++) {
				if(n%j == 0) {
					count++;
				}
			}
		    //for(int i =2 ;(long) i*i<=n;i++){
		    //    if(n%i==0){
		    //        res=false;
		    //        break;
		            
		    //    }
		    //}
		    if(count == 2){
		        System.out.println("yes");
		    }else{
		        System.out.println("no");
		    }
		    t--;
		}
		sc.close();
		


	}
}
