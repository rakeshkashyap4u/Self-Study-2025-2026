package com.rakesh.selfstudy.SelfStudy.patternpractise;

public class ShapeT1 {

	public static void main(String[] args) {
		
		
		drawit(10);

	}

	private static void drawit(int n) {
		
		for(int i=1; i<=n ;i++)
		{
			
			for(int j=i; j<=n;j++)
			{
				System.out.print("* ");
			}
			
			
			System.out.println();
		}
		
	}

}
