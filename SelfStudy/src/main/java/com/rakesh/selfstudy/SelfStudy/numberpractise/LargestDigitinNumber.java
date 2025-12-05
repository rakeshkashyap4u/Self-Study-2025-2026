package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class LargestDigitinNumber {

	public static void main(String[] args) {
		
		System.out.println("Enter the  number");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		
		largestDigitinNumber(num);

	}

	private static void largestDigitinNumber(int num) {
		
		int rem=0;
		int maxno=0;
		int org=num;
		
		while(num > 0)
		{
			rem = num%10;
			num=num/10;
			if(maxno < rem)
			{
				maxno=rem;
			}
		}
		System.out.println("Largest no in "+org+" is : "+maxno);
		
	}

}
