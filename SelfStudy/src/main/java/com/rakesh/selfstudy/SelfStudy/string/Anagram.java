package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

	public static void main(String[] args) {
	
		System.out.println("Enter the First  word");
		Scanner scan = new Scanner(System.in);
		String  word1= scan.nextLine();
		System.out.println("Enter the Second  word");
		
		String  word2= scan.nextLine();
		
		if(isAnagram(word1,word2))
			{
			System.out.println(" it a anagram");
			}
		else
		{
			System.out.println(" its not a anagram");
		}

	}

	public static boolean isAnagram(String w1, String w2) {
	    w1 = w1.toLowerCase();
	    w2 = w2.toLowerCase();
	    
	    if(w1.length() != w2.length()) return false; // length must match
	    
	    char[] arr1 = w1.toCharArray();
	    char[] arr2 = w2.toCharArray();
	    
	    Arrays.sort(arr1); // Sorting
	    Arrays.sort(arr2);
	    
	    return Arrays.equals(arr1, arr2); // Compare sorted result
	}

}
