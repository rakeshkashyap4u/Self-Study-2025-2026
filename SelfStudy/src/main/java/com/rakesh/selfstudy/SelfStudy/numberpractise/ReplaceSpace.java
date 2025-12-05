package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class ReplaceSpace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter the   String");
		Scanner scan = new Scanner(System.in);
		String  sent= scan.nextLine();
		replacespace(sent);

	}

	private static void replacespace(String sent) {
		// TODO Auto-generated method stub
		
	
		sent = sent.replace(" ", "_");
		System.out.println(sent);
		
	}

}
