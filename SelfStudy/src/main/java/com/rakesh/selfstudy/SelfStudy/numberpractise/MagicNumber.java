package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class MagicNumber {

	public static void main(String[] args) {
		
		System.out.println("Enter the  no");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		
		checkMagicNumber(num);

	}

	private static void checkMagicNumber(int num) {

	    num = num * num;     // square the number
	    int c = num;

	    while (c >= 10) {     // repeat until reduced to single digit
	        c = sumofDigit(c); 
	    }

	    System.out.println(c);
	    if (c == 1) {
	        System.out.println("Magic Number");
	    } else {
	        System.out.println("Not a Magic Number");
	    }
	}

	
	private static int   sumofDigit(int num) {
		// TODO Auto-generated method stub
		int sum=0;
		int rem=0;
	
		
		while(num > 0)
		{
			rem = num% 10;
			sum=sum+rem;
		
			num=num/10;
		}
		return sum;
	}
}
