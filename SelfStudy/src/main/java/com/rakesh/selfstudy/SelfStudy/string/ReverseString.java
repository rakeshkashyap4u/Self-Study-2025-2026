package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		System.out.println("Enter the  String");
		Scanner scan = new Scanner(System.in);
		String  str= scan.nextLine();
		
		reverseString(str);
		
		

	}

//	private static void reversestring(String str) {
//		
//	
//		char[] chars = str.toCharArray();
//		
//		String nstr="";
//
//		for(int i =chars.length-1; i >=0 ; i--)
//		
//		{
//			nstr=nstr+""+chars[i];
//			
//		}
//		
//		System.out.print(nstr);
//	}
//	
	 private static void reverseString(String str) {
	        StringBuilder reversed = new StringBuilder(str);
	        
	        System.out.println(reversed.reverse().toString());
	    }

}
