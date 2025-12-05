package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Enter the  no");
		Scanner scan = new Scanner(System.in);
		int start= scan.nextInt();
		
		factorail(start);
		
	}
	
	static void factorail(int num)
	{
		int fact=1;
		for(int i=1; i<=num;i++)
		{
		
			
			fact=fact*i;
			
		}
		
		System.out.println(fact);
	}

}
