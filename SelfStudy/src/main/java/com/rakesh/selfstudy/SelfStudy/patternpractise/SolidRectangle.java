package com.rakesh.selfstudy.SelfStudy.patternpractise;

import java.util.Scanner;

public class SolidRectangle {

	public static void main(String[] args) {
		
		System.out.println("Enter the  Length of Rectangle");
		Scanner scan = new Scanner(System.in);
		int l= scan.nextInt();
		System.out.println("Width of Rectangle");
		int b= scan.nextInt();
		
		drawRectangle(l,b);
	}

	private static void drawRectangle(int l, int b) {
		
		for(int i=0;i <l;i++)
		{
		
			for(int j=0;j <b;j++)
			{
				System.out.print("*  ");
			
			}
			System.out.println();
		}
		}
		
	

}
