package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Scanner;

public class CheckPallindromeString {

	public static void main(String[] args) {
		System.out.println("Enter the  String");
		Scanner scan = new Scanner(System.in);
		String  str= scan.nextLine();
		
		String rev= reverseString(str);
		
		if(rev.equals(str))
		{
			System.out.println(" Its Pallindrome String");
		}
		else
		{
			System.out.println(" Its not Pallindrome String");
		}
		
		

	}

//	
	 private static String reverseString(String str) {
	        StringBuilder reversed = new StringBuilder(str);
	        
	        
	        return reversed.reverse().toString();
	        
	       
	    }

}
