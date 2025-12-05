package com.rakesh.selfstudy.SelfStudy.string;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class RemoveDuplicateChracter {

	public static void main(String[] args) {
		
		System.out.println("Enter the  word");
		Scanner scan = new Scanner(System.in);
		String  str= scan.nextLine();
		
		removeDuplicateSimple(str);

	}

	private static void removeDuplicate(String str) {
	
		 str = str.toLowerCase();
		   String result = "";
		   HashMap<Character , Integer> wc = new HashMap<>();
			int cnt=0;
		 for (char ch : str.toCharArray()) {
			 wc.put(ch, wc.getOrDefault(ch, 0) + 1);
	        }
		 
			
			for (Map.Entry<Character, Integer> entry : wc.entrySet()) {
			  
			   
			    	result= result+entry.getKey();
			    
			}
		
		 System.out.println(" After Removing Duplicate : "+result);
	}

	
	public static void removeDuplicateSimple(String str) {
	    str = str.toLowerCase();
	    StringBuilder result = new StringBuilder();

	    for (char ch : str.toCharArray()) {
	        if (result.indexOf(String.valueOf(ch)) == -1) {  // if not already added
	            result.append(ch);
	        }
	    }

	    System.out.println("After Removing Duplicate: " + result.toString());
	}
}
