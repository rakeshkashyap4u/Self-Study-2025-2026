package com.rakesh.selfstudy.SelfStudy.patternpractise;

public class ShapeT3 {

	public static void main(String[] args) {
		
		
		drawit(10);

	}

	private static void drawit(int n) {
		
		for(int i=1; i<=n ;i++)
		{
			
			for(int j=1; j<=i ;j++)
			{
				System.out.print("  ");
			}
			for(int j=i; j<=n;j++)
			{
				System.out.print("* ");
			}
			
			System.out.println();
		}
		
	}

}
