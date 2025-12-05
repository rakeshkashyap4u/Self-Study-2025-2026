package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class CountDigitinNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter the  no");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		getcount(num);
		

	}
	
	static void getcount(int num)
	{
		int rem=0;
		int c=0;
		int o=num;
		while(num > 0)
		{
			 num=num/10;
			 c++;
			
		}
		System.out.println(" didgit count in "+o+ " is "+c);
	}

}
