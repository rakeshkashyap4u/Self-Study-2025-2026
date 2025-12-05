package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Scanner;

public class RemoveVowels {

	public static void main(String[] args) {
	
		System.out.println("Enter the  word");
		Scanner scan = new Scanner(System.in);
		String  str= scan.nextLine();
		
		removeVowel(str);

	}

	private static void removeVowel(String str) {
	
	    str = str.toLowerCase();
	    
	  
	       

	        String result = "";

	        for (char ch : str.toCharArray()) {
	        
	            if ("aeiouAEIOU".indexOf(ch) == -1) {  // if NOT vowel
	                result += ch;
	            }
	        }
	        System.out.println("After removing vowels: " + result);
	   
	    
	   
	}

}
