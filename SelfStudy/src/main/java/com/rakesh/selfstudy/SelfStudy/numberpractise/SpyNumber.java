package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class SpyNumber {

	public static void main(String[] args) {
		
		System.out.println("Enter the start :");

		Scanner scan = new Scanner(System.in);
		int num = scan.nextInt();

		checkspyNumber(num);

	}

	private static void checkspyNumber(int num) {
		
		int sum=0;
		int mul =1;
		int rem=0;
		int org=num;
		
		while(num > 0)
		{
			rem = num % 10;
			sum=sum+rem;
			mul=mul*rem;
			num=num/10;
		}
		
		if(sum==mul)
		{
			System.out.println(org+" is a spy number");
		}
		else
		{
			System.out.println(org+" is a not a spy number");
		}
		
		
	}

}
