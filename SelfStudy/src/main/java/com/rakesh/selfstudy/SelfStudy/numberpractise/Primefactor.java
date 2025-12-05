package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.ArrayList;
import java.util.Scanner;

public class Primefactor {

	public static void main(String[] args) {

		System.out.println("Enter the start :");

		Scanner scan = new Scanner(System.in);
		int num = scan.nextInt();

		getPrimefactor(num);

	}

	private static void getPrimefactor(int num) {

		ArrayList<Integer> list = new ArrayList<>();

		for (int no = 2; no <= num; no++) {
			// i=1
			boolean isPrime = true;
			for (int j = 2; j * j <= no; j++) {
				if (no % j == 0) {

					isPrime = false;
					break;
				}

			}

			if (isPrime) {

				if (num % no == 0) {

					list.add(no);
				}

			}

		}
		System.out.println(list);

	}

}
