package com.rakesh.selfstudy.SelfStudy.string;



import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class WordCount {

	public static void main(String[] args) {
		
		
		System.out.println("Enter the  String");
		Scanner scan = new Scanner(System.in);
		String  str= scan.nextLine();
		
		wordcount(str);

	}
	
	

	private static void wordcount(String str) {
		
		String [] words = str.split(" ");
		HashMap<String , Integer> wc = new HashMap<>();
		int cnt=0;
		
		for(String  word : words)
		{
			wc.put(word, wc.getOrDefault(word, 0) + 1);
		}
		
		for (Map.Entry<String, Integer> entry : wc.entrySet()) {
		    System.out.println(entry.getKey() + " = " + entry.getValue());
		}
	}

}
