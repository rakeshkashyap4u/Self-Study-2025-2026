package com.rakesh.selfstudy.SelfStudy.youtube;

import java.util.Scanner;

public class AlphabetCellingDSA {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String [] alphabet = {"c","e","f","j","l","o","r","t","u"};
		
	//System.out.println("c".compareTo("o")); // -12
	//	System.out.println("c".compareTo("a")); // 2
		  System.out.println("Enter the String: ");
		  Scanner scan = new Scanner(System.in);
		  String target = scan.next();
		  
		  String foundString = getCellingAlphabet(alphabet,target);
		  System.out.println("Found String neartest largest is "+foundString);

	}
	
	
	
	static String getCellingAlphabet(String[] srr, String target) {
	    int start = 0;
	    int end = srr.length - 1;

	    while(start <= end) {
	        int mid = (start + end) / 2;

	        if (target.compareTo(srr[mid]) < 0) {
	            end = mid - 1;      // mid might be the answer, but we check left side
	        } else {
	            start = mid + 1;    // need strictly greater → go right
	        }
	    }

	    // start will stop at first greater element OR beyond array end
	    return srr[start % srr.length]; // % handles wrap-around without extra variable
	}

}
