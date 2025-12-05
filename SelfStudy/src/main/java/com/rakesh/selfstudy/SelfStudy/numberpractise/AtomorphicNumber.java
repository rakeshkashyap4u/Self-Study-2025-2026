package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class AtomorphicNumber {

	public static void main(String[] args) {
		
		System.out.println("Enter the  no");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		
		checkAtomophicnumber(num);

	}

	private static void checkAtomophicnumber(int num) {
		// TODO Auto-generated method stub
		
		int sqaure= num*num;
		
		if(sqaure%10==num)
		{
			System.out.println(num+"  is Atomorphic no");
		}
		else
		{
			System.out.println(num+" not  is Atomorphic no");
		}
		
	}

}
