package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Scanner;

public class LongestWordinString {
	
	public static void main(String[] args) {
		System.out.println("Enter the   String");
		Scanner scan = new Scanner(System.in);
		String  sent= scan.nextLine();
		longestword(sent);
	}

	private static void longestword(String sent) {
	
	String[] wrds = sent.split(" ");
	
	     String longestwrd="";
		
		for(String wrd :wrds){
			
			if(longestwrd.length() < wrd.length())
			{
				longestwrd=wrd;
			}
			
			
			
		}
		
		System.out.println("Longest word in String is \n"+longestwrd);
	}

}
