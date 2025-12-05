package com.rakesh.selfstudy.SelfStudy.patternpractise;

public class KDesign {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		drawK(5);
	}

	
	private static void drawK(int len) {
		
		for(int i=0;i <len;i++)
		{
			for(int j=len;j>i;j--)
			{
				System.out.print("*");
			
			}
			System.out.println();
		
			
		
		}
		for(int i=0;i <len;i++)
		{
		
			for(int j=0;j <i;j++)
			{
				System.out.print("*");
			
			}
			System.out.println();
		}
		}
	}
		
		
	

