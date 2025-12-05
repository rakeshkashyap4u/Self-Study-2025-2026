package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Scanner;

public class ShortestWordinString {

	public static void main(String[] args) {
		System.out.println("Enter the   String");
		Scanner scan = new Scanner(System.in);
		String  sent= scan.nextLine();
		longestword(sent);
	}

	private static void longestword(String sent) {
	
	String[] wrds = sent.split(" ");
	
	     String shortestword=wrds[0];
		
		for(String wrd :wrds){
			
			if(shortestword.length() > wrd.length())
			{
				shortestword=wrd;
			}
			
			
			
		}
		
		System.out.println("Shortest word in String is  \n"+shortestword);
	}

}
