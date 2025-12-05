package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class ReverseNumber {
	
	public static void main(String[] args) {
		
		System.out.println("Enter the  no");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		reverseit(num);
	}

	private static void reverseit(int num) {
		// TODO Auto-generated method stub
		
		int rem=0;
		int temp=0;
		
		while(num > 0)
		{
			rem = num% 10;
			temp =temp*10+rem;
			num=num/10;
			
		}
		System.out.println(temp);
		
	}

}
