package com.rakesh.selfstudy.SelfStudy.string;

public class Permutations {
    
    // Function to print permutations
    public static void permute(String str, String result) {
        if (str.length() == 0) {
            System.out.println(result);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            
            String remaining = str.substring(0, i) + str.substring(i + 1);
System.out.println("remaining ="+remaining);
            permute(remaining, result + ch);
        }
    }

    public static void main(String[] args) {
        String s = "abc";
        System.out.println("Permutations of " + s + ":");
        permute(s, "");
    }
}
