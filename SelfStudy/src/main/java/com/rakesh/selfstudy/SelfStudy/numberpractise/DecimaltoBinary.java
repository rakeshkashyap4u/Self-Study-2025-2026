package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class DecimaltoBinary {

	public static void main(String[] args) {
	
		System.out.println("Enter the Decimal no :");

		Scanner scan = new Scanner(System.in);
		int num = scan.nextInt();

		getBinary(num);
	}

	private static void getBinary(int num) {
		
		int rem=0;
	
		String temp="";
		
		// 10
		while(num > 0)
		{
			rem= num%2; // rem= 0; // 1
			num= num /2; // num=5 // 2
			temp = rem+""+temp;
			
		}
		
		System.out.println(temp);
		
		
	}

}
