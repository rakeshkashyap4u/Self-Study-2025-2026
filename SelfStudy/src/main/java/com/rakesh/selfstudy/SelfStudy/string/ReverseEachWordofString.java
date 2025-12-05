package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Scanner;

public class ReverseEachWordofString {

	public static void main(String[] args) {
		System.out.println("Enter the   String");
		Scanner scan = new Scanner(System.in);
		String  sent= scan.nextLine();
		reverseit(sent);

	}

	private static void reverseit(String sent) {
		
		String rslt="";
		
		String[] wrds = sent.split(" ");
		
		for(String wrd :wrds){
		  
			StringBuilder sb = new StringBuilder(wrd);
			
			sb = sb.reverse();
			
			rslt = rslt+" "+sb;
		
		}
		
		rslt= rslt.trim();
		System.out.println(rslt);
		
	}

}
