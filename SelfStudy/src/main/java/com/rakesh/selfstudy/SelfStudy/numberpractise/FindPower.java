package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class FindPower {

	public static void main(String[] args) {
		
		System.out.println("Enter the  no");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		System.out.println("Enter the  power");
		int pow= scan.nextInt();
		findPower(num,pow);

	}

	private static void findPower(int num, int pow) {
		// TODO Auto-generated method stub
		int fno=num;;
		for(int i =1; i <=pow;i++ )
		{
			fno=fno*num;
		}
		
		System.out.println(num+" Power of "+pow+" is "+fno);
	}

}
