package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the start no");
		Scanner scan = new Scanner(System.in);
		int start= scan.nextInt();
	//	int num = scan.nextInt();
//		if(iseven(num))
//			{
//				System.out.println(num+" is even no");
//			}
//			else
//			{
//				System.out.println(num+" is odd no");
//			}

		System.out.println("Enter the end no");
		
		int end= scan.nextInt();
		evenoddinrange(start, end);

	}
	
	static boolean iseven(int num)
	{
		return num%2==0;
	}
	
	static void evenoddinrange(int start,int end) {
		
		String even= "Even=";
		String odd= "Odd=";
		for(int i=start ; i<= end ;i++)
		{
			if(i%2==0)
			{
				even=even+","+i;
		}
			else
			{
				odd = odd+","+i;
			}
		
	}
		System.out.println(even);
		System.out.println(odd);
	}
}
