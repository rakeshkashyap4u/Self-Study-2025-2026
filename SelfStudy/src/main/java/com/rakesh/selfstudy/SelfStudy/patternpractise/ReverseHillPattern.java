package com.rakesh.selfstudy.SelfStudy.patternpractise;

public class ReverseHillPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		drawit(10);
	}

static void drawit(int num) {
		
		for(int i=1 ; i<=num ;i++)
		{
			
			for(int j=1; j <=i; j++)
			{
				System.out.print("  ");
			}
			for(int j=i; j <num; j++)
			{
				System.out.print("* ");
			}
			for(int j=i; j <=num; j++)
			{
				System.out.print("* ");
			}
			
			System.out.println();
			
		}
	}

}
