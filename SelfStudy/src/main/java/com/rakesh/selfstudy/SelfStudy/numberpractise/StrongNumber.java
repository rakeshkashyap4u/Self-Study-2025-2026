package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.ArrayList;
import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		System.out.println("Enter the  no");
//		Scanner scan = new Scanner(System.in);
//		int num= scan.nextInt();
//		getStrongnum(num);
		
		System.out.println("Enter the start :");

		Scanner scan = new Scanner(System.in);
		int start = scan.nextInt();
		System.out.println("Enter the end :");

		int end = scan.nextInt();
	

		getStrongnumfromrange(start, end);
	}

	private static void getStrongnumfromrange(int start, int end) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer> list = new ArrayList<>();		
		for(int j=start ; j <=end ; j++)
		{
			int temp=0;
			int rem=0;
			int org=j;
			int num=j;
			
			//num=143
			
			while(num > 0)
			{
				rem = num % 10;  // rem =3
				int fact=1;
				num=num/10;
				  
				for(int i=1; i <= rem ; i++)
				{
					fact=fact*i;
				}
				
				temp=fact+temp;
			}
			if(org==temp) {
			//	System.out.println(org+" is  strong no");
				list.add(temp);
			}
			
		
		}
		
		System.out.println(list);
	}

	static void getStrongnum(int num)
	{
		int temp=0;
		int rem=0;
		int org=num;
		
		//num=143
		
		while(num > 0)
		{
			rem = num % 10;  // rem =3
			int fact=1;
			num=num/10;
			  
			for(int i=1; i <= rem ; i++)
			{
				fact=fact*i;
			}
			
			temp=fact+temp;
		}
		if(org==temp) {
			System.out.println(org+" is  strong no");
		}
		else
		{
			System.out.println(org+" is  not strong no");
		}
	
	}
	
}
