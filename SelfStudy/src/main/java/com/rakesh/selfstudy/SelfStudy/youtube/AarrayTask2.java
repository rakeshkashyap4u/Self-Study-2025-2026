package com.rakesh.selfstudy.SelfStudy.youtube;

import java.util.Arrays;
import java.util.Scanner;

public class AarrayTask2 {

	public static void main(String[] args) {
		
		System.out.println("Enter the  digit count");
		Scanner scan = new Scanner(System.in);
		int cnt= scan.nextInt();
	
		int fcnt=0;
		
		  int[] arr = {17881, 6,432, 3425, 5432, 101, 34346, 40, 54, 5,10346};
		  
		  for(int i=0; i < arr.length ; i++)
		  {
			  int count =(int) (Math.log10(Math.abs(arr[i])) + 1);
		
			  if(count==cnt)
			  {
				  fcnt=fcnt+1;;
			  }
		  }
		  
		  System.out.println(" Total element in "+Arrays.toString(arr)+ " \nhaving count of "+cnt+ " is  \n"+fcnt);

	}
}
