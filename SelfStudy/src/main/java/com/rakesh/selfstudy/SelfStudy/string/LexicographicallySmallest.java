package com.rakesh.selfstudy.SelfStudy.string;



import java.util.Scanner;

public class LexicographicallySmallest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of strings:");
        int n = sc.nextInt();
        sc.nextLine(); // to clear buffer

        System.out.println("Enter the strings:");
        String smallest = sc.nextLine(); // assume first string is smallest

        for (int i = 1; i < n; i++) {
            String next = sc.nextLine();

            if (next.compareTo(smallest) < 0) { 
                smallest = next;
            }
        }

        System.out.println("Lexicographically smallest string is: " + smallest);
    }
}
