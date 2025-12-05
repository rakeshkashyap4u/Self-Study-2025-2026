package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class HarshadNumber {

	public static void main(String[] args) {
		
		System.out.println("Enter the  number");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		
		checkHarShadNumber(num);

	}

	private static void checkHarShadNumber(int num) {
		
		int rem=0;
		int temp=0;
		int org=num;
		
		while(num > 0)
		{
			rem = num % 10;
			
			temp=temp+rem;
			num=num/10;
		}
		System.out.println(org);
		System.out.println(temp);
		if(org%temp==0)
		{
			System.out.println(org+" is HarShad Number");
		}
		else
		{
			System.out.println(org+" is not a HarShad Number");
		}
		
	}

}
