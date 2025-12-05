package com.rakesh.selfstudy.SelfStudy.youtube;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class AarrayTask3 {

	public static void main(String[] args) {

		// get highest sum element

		int[][] ar = new int[][] { { 1, 2, 9 }, { 3, 4, 1 }, { 2, 4, 5 }, { 5, 2, 4 }, { 5, 7, 1 }, { 4, 6, 1 } };

		int[] temp = null;

		int max = Integer.MIN_VALUE;

		for (int i = 0; i < ar.length; i++) {
			int sum = 0;

			for (int j = 0; j < ar[i].length; j++) {
				sum = sum + ar[i][j];
			}

			if (sum > max) {
				max = sum;
				temp = ar[i];
			}

		}

		System.out.println(" Highest sum of element is " + max);
		System.out.println("and element is" + Arrays.toString(temp));

	}

}
