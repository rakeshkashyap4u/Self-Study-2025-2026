package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Scanner;

public class CountVowelandConsonent {

	public static void main(String[] args) {
		
		System.out.println("Enter the  String");
		Scanner scan = new Scanner(System.in);
		String  str= scan.nextLine();
		
		countIt(str);

	}

	private static void countIt(String str) {
	    str = str.toLowerCase();
	    int vowelCount = 0, consonantCount = 0;

	    for (int i = 0; i < str.length(); i++) {
	        char ch = str.charAt(i);

	        if (ch >= 'a' && ch <= 'z') {        // check only alphabets
	            if ("aeiou".indexOf(ch) != -1) { // check vowel
	                vowelCount++;
	            } else {
	                consonantCount++;
	            }
	        }
	    }

	    System.out.println("Vowels: " + vowelCount);
	    System.out.println("Consonants: " + consonantCount);
	}

}
