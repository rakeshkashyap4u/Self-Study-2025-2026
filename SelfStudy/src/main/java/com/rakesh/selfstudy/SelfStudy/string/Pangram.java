package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Scanner;

public class Pangram {
	public static void main(String[] args) {
		
		  Scanner scan = new Scanner(System.in);
		    System.out.println("Enter a sentence:");
		    String sentence = scan.nextLine();

		    if (isPangram(sentence)) {
		        System.out.println("It IS a Pangram.");
		    } else {
		        System.out.println("It is NOT a Pangram.");
		    }
	}



public static boolean isPangram(String str) {
    str = str.toLowerCase();
    
    for (char ch = 'a'; ch <= 'z'; ch++) {
        if (!str.contains(String.valueOf(ch))) {
            return false;
        }
    }
    return true;
}
}