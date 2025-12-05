package com.rakesh.selfstudy.SelfStudy.patternpractise;

public class ButterFlypattern {

	
		
		  public static void main(String[] args) {
		        butterfly(9);   // number of rows for each wing
		    }

		    static void butterfly(int n) {

		        // Upper half
		        for (int i = 1; i <= n; i++) {
		        
		        	for(int j=1;j<=i;j++)
		        	{
		        		System.out.print("* ");
		        	}
		        

		        	for(int j=i;j<n;j++)
		        	{
		        		System.out.print("  ");
		        	}
		        	for(int j=i;j<n;j++)
		        	{
		        		System.out.print("  ");
		        	}
		        	
		        	for(int j=1;j<=i;j++)
		        	{
		        		System.out.print("* ");
		        	}
		        	
		            System.out.println();
		        }
		        
		        for (int i = 1; i < n; i++) {
			        
		        	for(int j=i;j<=n;j++)
		        	{
		        		System.out.print("* ");
		        	}
		        

		        	for(int j=1;j<i;j++)
		        	{
		        		System.out.print("  ");
		        	}
		        	
		        	for(int j=1;j<i;j++)
		        	{
		        		System.out.print("  ");
		        	}
		           
		        	
		        	for(int j=i;j<=n;j++)
		        	{
		        		System.out.print("* ");
		        	}
		        	
		            System.out.println();
		        }
		    }
	}