package com.rakesh.selfstudy.SelfStudy.string;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FrequencyofCharcter {

	public static void main(String[] args) {
		
		System.out.println("Enter the  word");
		Scanner scan = new Scanner(System.in);
		String  str= scan.nextLine();
		
		getFrequency(str);

	}

	private static void getFrequency(String str) {
	
		str = str.toLowerCase();
		char [] chrs = str.toCharArray();
		HashMap<Character , Integer> wc = new HashMap<>();
		int cnt=0;
		
		for(char  ch : chrs)
		{
			if (ch != ' ')
			wc.put(ch, wc.getOrDefault(ch, 0) + 1);		
		}
		
		for(Map.Entry<Character, Integer> map : wc.entrySet())
		{
			System.out.println("{"+map.getKey()+" "+map.getValue()+ " times }");
		}
		
	}

}
