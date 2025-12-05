package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class SwapTwoNumbers {

	public static void main(String[] args) {
		
		
		System.out.println("Enter the no A :");

		Scanner scan = new Scanner(System.in);
		int a = scan.nextInt();
		System.out.println("Enter the no B :");

		int b = scan.nextInt();
	
		System.out.println(" You Enter A ="+a+" and B= "+b);

		swaptwono(a, b);

	}

	private static void swaptwono(int a, int b) {
		// TODO Auto-generated method stub
		 //a=5 ,b=10
		a=a+b; // a=15
		b=a-b ; // b= 15-10 =5
		a=a-b; // a = 15-5= 10
		
		System.out.println(" Now A ="+a+" and B= "+b);
	}

}
