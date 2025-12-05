package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class SmallestDigitinNumber {

	public static void main(String[] args) {
		
		System.out.println("Enter the  number");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		
		smallestDigitinNumber(num);

	}

	private static void smallestDigitinNumber(int num) {
		
		int rem=0;
		int maxno=num;
		int org=num;
		
		while(num > 0)
		{
			
			rem = num%10;
			num=num/10;
			if(maxno > rem)
			{
				maxno=rem;
			}
		}
		System.out.println("Smallest no in "+org+" is : "+maxno);
		
	}

}
