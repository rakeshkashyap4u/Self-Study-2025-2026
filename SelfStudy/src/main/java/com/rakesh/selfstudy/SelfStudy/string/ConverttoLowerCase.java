package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Scanner;

public class ConverttoLowerCase {

	public static void main(String[] args) {
		
		System.out.println("Enter the   word");
		Scanner scan = new Scanner(System.in);
		String  word= scan.nextLine();
		converttolowercase(word);

	}

	private static void converttolowercase(String word) {
	
		char[] ch = word.toCharArray();
		String wrd="";
		
		for(char chars : ch)
		{
			int asc=  (int) chars;
			asc=asc+32;
			
			wrd= wrd+""+(char) asc;
		}
		
		System.out.println(" in lowercase \n"+wrd);
		
	}

}
