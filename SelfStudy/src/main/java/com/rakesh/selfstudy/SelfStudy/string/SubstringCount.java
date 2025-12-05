package com.rakesh.selfstudy.SelfStudy.string;

import java.util.Scanner;

public class SubstringCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter main string: ");
        String mainString = sc.nextLine();

        System.out.print("Enter substring: ");
        String subString = sc.nextLine();

        int count = 0;
        int subLen = subString.length();

        for (int i = 0; i <= mainString.length() - subLen; i++) {
            String part = mainString.substring(i, i + subLen);
         
            if (part.equals(subString)) {
                count++;
            }
        }

        System.out.println("Occurrences: " + count);
    }
}
