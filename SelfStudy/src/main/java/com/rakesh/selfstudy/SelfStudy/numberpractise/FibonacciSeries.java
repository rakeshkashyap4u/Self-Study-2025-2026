package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.ArrayList;
import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
	
		System.out.println("Enter the  no till you want fibonnaci series");
		Scanner scan = new Scanner(System.in);
		int num= scan.nextInt();
		
		getfbn(num);

	}
	
	
	static void getfbn(int num)
	{
		ArrayList<Integer> list = new ArrayList<>();
		int sum=0;
		int a=0;
		int b=1;
		
		list.add(a);
		list.add(b);
	
		  int j =0;
		for(int i=0;i<=num;i++)
		{
	
		sum=a+b;  // sum= 0+1 // 1+1; // 2+1 // 
		 a = b;       // a =1 // a= 1 // a=2
         b = sum;  // b=1 // b=2   //b=3
			
		list.add(sum);
		
		}
		System.out.println(list);
	}
  // 0 1  1
	//0  1 1 2 3 5 8 13 21 34
	// i i+1 , 
	// 0
	// 1
	// 1
	// 2
	// 4
	// 

}
