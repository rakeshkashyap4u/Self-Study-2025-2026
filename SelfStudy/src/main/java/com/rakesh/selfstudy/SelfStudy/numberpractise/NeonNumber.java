package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
	
		System.out.println("Enter the  number");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		
		checkNeonNumber(num);

	}

	private static void checkNeonNumber(int num) {
	
		int sqr = num*num;
		int rem =0;
		int temp=0;
		
		while(sqr > 0)
		{
			rem = sqr%10;
			temp=temp+rem;
			sqr=sqr/10;
		}
		
		if(temp==num)
		{
			System.out.println(num+" is Neon number");
		}
		else
		{
			System.out.println(num+" is not a Neon number");
		}
		
	}

}
