package com.rakesh.selfstudy.SelfStudy.patternpractise;

public class ZeroOnePattern {

	public static void main(String[] args) {
		
		
		drawit(10);

	}

	private static void drawit(int n) {
		
		for(int i=1; i<=n ;i++)
		{
			
			for(int j=1; j<=i ;j++)
			{
				if((i+j)%2==0)
				{
					System.out.print("0 ");
				}
				else
				{
					System.out.print("1 ");
				}
			}
			
			
			System.out.println();
		}
		
	}

}
