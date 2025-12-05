package com.rakesh.selfstudy.SelfStudy.patternpractise;

public class CrossPattern {

	public static void main(String[] args) {
		drawIt(5);

	}

	
	  private static void drawIt(int n) {

	        for (int i = 1; i <= n; i++) {
	            for (int j = 1; j <= n; j++) {

	                if (i == j || i + j == n + 1) {
	                    System.out.print("* ");
	                } else {
	                    System.out.print("  ");
	                }
	            }
	            System.out.println();
	        }

	    }
	}


