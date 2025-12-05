package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class SumofDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the  no");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		
		sumofDigit(num);

	}

	private static void sumofDigit(int num) {
		// TODO Auto-generated method stub
		int sum=0;
		int rem=0;
		int mul=1;
		
		while(num > 0)
		{
			rem = num% 10;
			sum=sum+rem;
			 mul=mul*rem;
			num=num/10;
		}
		System.out.println(sum);
		System.out.println(mul);
	}

}
