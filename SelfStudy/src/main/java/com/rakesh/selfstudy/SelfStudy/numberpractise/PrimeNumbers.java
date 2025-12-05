package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class PrimeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		System.out.println("Enter the no:-\n");
//		
//		Scanner scan = new Scanner(System.in);
//		int num= scan.nextInt();
//		
//		if(isPrime(num))
//		{
//			System.out.println(num+" is Prime no");
//		}
//		else
//		{
//			System.out.println(num+" is no Prime no");
//		}

		System.out.println("Enter the start :");

		Scanner scan = new Scanner(System.in);
		int start = scan.nextInt();
		System.out.println("Enter the end :");

		int end = scan.nextInt();

		getPrimefromrange(start, end);

	}

	static boolean isPrime(int no) {

		for (int i = 2; i * i <= no; i++) {
			if (no % i == 0) {
				return false;
			}
		}
		return true;
	}

	static void getPrimefromrange(int start, int end) {

		for (int no = start; no <= end; no++) // i=1 ; end=100
		{
			// i=1
			boolean isPrime = true;
			for (int j = 2; j * j <= no; j++) {
				if (no % j == 0) {

					isPrime = false;
					break;
				}

			}

			if (isPrime) {
				System.out.println(no);
			}

		}

	}
	
	
}
