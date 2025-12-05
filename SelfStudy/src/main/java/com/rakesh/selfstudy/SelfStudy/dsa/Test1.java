package com.rakesh.selfstudy.SelfStudy.dsa;

import java.util.Arrays;
import java.util.Scanner;

public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);

		System.out.println("Enter number of rows:");
		int row = scan.nextInt();

		System.out.println("Enter number of columns:");
		int col = scan.nextInt();

		int[][] mat = new int[row][col];

		for(int i = 0; i < row; i++) {
		    for(int j = 0; j < col; j++) {
		        mat[i][j] = scan.nextInt();  // only enter value
		    }
		}

		System.out.println(Arrays.deepToString(mat));

}
}
