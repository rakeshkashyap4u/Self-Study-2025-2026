package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class PerfectNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter the  no");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		
		if(checkpefectno(num))
		{
			System.out.println("its perfect no");
		}
		else {
			System.out.println("its not a perfect no");
		}

	}

	private static boolean checkpefectno(int num) {
		// TODO Auto-generated method stub
		int sum=0;
		 for(int i=1; i <num ;i++)
		 {
			
			 if(num%i ==0)
			 {
				 System.out.println(i+" is divisible by"+num);
				sum=sum+i; 
				System.out.println(sum);
			 }
			 
		 }
		 
		 if(sum==num)
		 {
			 return true;
		 }
		
		
		return false;
	}

}
