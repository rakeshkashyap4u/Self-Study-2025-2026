package com.rakesh.selfstudy.SelfStudy.string;

import java.util.*;

public class IsomorphicCheck {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter first string:");
        String s1 = sc.nextLine();
        
        System.out.println("Enter second string:");
        String s2 = sc.nextLine();
        
        System.out.println(isIsomorphic(s1, s2) ? "Isomorphic" : "Not Isomorphic");
    }

    public static boolean isIsomorphic(String s1, String s2) {

        if (s1.length() != s2.length()) return false;

        Map<Character, Character> map1 = new HashMap<>();
        Map<Character, Character> map2 = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            char a = s1.charAt(i);
            char b = s2.charAt(i);

            System.out.println("a ="+a);
            System.out.println("b ="+b);
            if (map1.containsKey(a) && map1.get(a) != b) return false;
            if (map2.containsKey(b) && map2.get(b) != a) return false;

            map1.put(a, b);
            map2.put(b, a);
        }
        return true;
    }
}
