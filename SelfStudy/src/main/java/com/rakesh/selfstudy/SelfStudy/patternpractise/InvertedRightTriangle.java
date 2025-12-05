package com.rakesh.selfstudy.SelfStudy.patternpractise;

import java.util.Scanner;

public class InvertedRightTriangle {

	public static void main(String[] args) {
		
		int len=10;
		
		drawTriangle(len);

	}

	private static void drawTriangle(int len) {
	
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


