package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class PallindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter the  no");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		
		checkplalindrome(num);
		if(checkplalindrome(num))
		{
			System.out.println("pallindrome no");
		}
		else
		{
			System.out.println("no pallindrome no");
		}

	}

	static boolean checkplalindrome(int num)
	{
	
		int temp=0;
		int o =num;
		
		while(num >0)
		{
			int rem = num%10;
			
			temp = temp * 10 + rem;
		
			num=num/10;
		
		}
		
	
		 if(o==temp)
			 return true;
		
		 else
		return false;
	}
}
