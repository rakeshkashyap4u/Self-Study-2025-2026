package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class TableofNumber {

	public static void main(String[] args) {
		
		System.out.println("Enter the  no of which table you want");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		
		tableofNumber(num);

	}

	private static void tableofNumber(int num) {
		
		for(int i=1; i <=10 ; i++)
		{
			System.out.println(num+" x "+i+ "= "+(num*i));
		}
		
	}

}
