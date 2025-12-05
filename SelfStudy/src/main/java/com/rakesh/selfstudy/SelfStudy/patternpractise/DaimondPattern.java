package com.rakesh.selfstudy.SelfStudy.patternpractise;

public class DaimondPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		printDiamond(10);
	}
	
	 static void printDiamond(int n) {

	        // Upper part
	        for (int i = 1; i <= n; i++) {
	            // spaces
	            for (int s = 1; s <= n - i; s++) {
	                System.out.print("*");
	            }
	            // stars
	            for (int j = 1; j <= (2 * i - 1); j++) {
	                System.out.print(" ");
	            }
	            System.out.println();
	        }

	        // Lower part
	        for (int i = n - 1; i >= 1; i--) {
	            // spaces
	            for (int s = 1; s <= n - i; s++) {
	                System.out.print("*");
	            }
	            // stars
	            for (int j = 1; j <= (2 * i - 1); j++) {
	                System.out.print(" ");
	            }
	            System.out.println();
	        }
	    }
}
