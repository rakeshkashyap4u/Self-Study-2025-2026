package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class TrailingZeroFactorial {

	public static void main(String[] args) {
		
		System.out.println("Enter the  no");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		
		getTrailingZero(num);

	}

	private static void getTrailingZero(int num) {
		
		
		
		int mul=5;
		int temp=0;
		int org=num;
		
		while(num > 0)
		{
		
		
			num=org/mul;
		
			temp=temp+num;
		
			mul=mul*5;
			
		}
		
		System.out.println(" Tariling 0 in "+org+ "!  is  "+temp);
		
	}

}
