package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class SumofDigitRecursion {

	public static void main(String[] args) {
	
		System.out.println("Enter the  no");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		int sim =sumofDigit(num,0);
		System.out.println(sim);
	}

	private static int  sumofDigit(int num,int sum) {
		// TODO Auto-generated method stub
		
		 if (num == 0) {
	            return sum;
	        }
	
		int rem=0;
	
			rem = num% 10;
			sum=sum+rem;
		
			
			return sumofDigit(num/10, sum);
		
		
		
	}
}
