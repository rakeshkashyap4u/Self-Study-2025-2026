package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Scanner;

public class Rotation {
	
	public static void main(String[] args) {
		
		System.out.println("Enter the   word");
		Scanner scan = new Scanner(System.in);
		String  word1= scan.nextLine();
		System.out.println("Enter the Second  word");
		
		String  word2= scan.nextLine();
		
		word1= word1+word1;
		
		if(word1.contains(word2))
		{
			System.out.println(" its is rotations");
		}
		else
		{
			System.out.println(" its not a rotations");
		}
		
	}

}
