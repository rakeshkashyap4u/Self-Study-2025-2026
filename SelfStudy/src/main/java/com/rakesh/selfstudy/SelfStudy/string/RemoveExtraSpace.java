package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Scanner;

public class RemoveExtraSpace {

	public static void main(String[] args) {
	
		System.out.println("Enter the   String");
		Scanner scan = new Scanner(System.in);
		String  word1= scan.nextLine();
		
		word1=word1.replaceAll("\\s+", " ");
		
		System.out.println(word1);

	}

}
