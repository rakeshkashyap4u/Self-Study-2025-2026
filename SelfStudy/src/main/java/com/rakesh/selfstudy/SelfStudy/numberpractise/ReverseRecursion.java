package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class ReverseRecursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the  no");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		 int reversed = reverse(num, 0);
	        System.out.println(reversed);  
	}

	 public static int reverse(int n, int rev) {
	        if (n == 0) {
	            return rev;   // base case
	        }
	        int digit = n % 10;         // get last digit
	        rev = rev * 10 + digit;     // build reversed number
	        return reverse(n / 10, rev); // recursive call
	    }
	}


