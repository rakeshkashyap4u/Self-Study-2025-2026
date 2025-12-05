package com.rakesh.selfstudy.SelfStudy.numberpatternpractise;

public class NumberIncreasingPattern {

	public static void main(String[] args) {
		
		drawIt(10);

	}

	private static void drawIt(int n) {
		
		
	        int num = 1;  // starting number
		for(int i=1; i<=n ; i++)
		{
			for(int j=1; j <=i ;j++)
			{
				   System.out.print(num + " ");
	                num++;  // increase number each time
			}
			System.out.println();
		}
		
	}

}
