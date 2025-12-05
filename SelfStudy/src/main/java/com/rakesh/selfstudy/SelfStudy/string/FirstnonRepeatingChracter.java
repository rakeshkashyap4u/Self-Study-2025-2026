package com.rakesh.selfstudy.SelfStudy.string;

import java.util.HashMap;
import java.util.Scanner;

public class FirstnonRepeatingChracter {

    public static void main(String[] args) {

        System.out.println("Enter the String:");
        Scanner scan = new Scanner(System.in);
        String word = scan.nextLine();
        
        System.out.println("First non-repeating character: " + getfirstnonrepeating(word));
    }

    private static String getfirstnonrepeating(String word) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Count frequencies
        for (char ch : word.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Return first character with count = 1
        for (char ch : word.toCharArray()) {
            if (map.get(ch) == 1) {
                return String.valueOf(ch);
            }
        }

        return "No non-repeating character";
    }
}
