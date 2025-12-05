package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class SumofnNaturalNumber {

	public static void main(String[] args) {
		
		System.out.println("Enter the  number till sum u want of first natural no");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		sumofnaturalno(num);

	}

	private static void sumofnaturalno(int num) {
		
		int temp=0;
		for(int i=1; i <=num; i++)
		{
			temp=temp+i;
		}
		System.out.println("Sum of natural no till "+num+ " is  "+temp);
		
		int sumn= (num*(num+1))/2;
		System.out.println(sumn);
		
		
	}

}
