package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.ArrayList;
import java.util.Scanner;

public class ArmStrongno {

	public static void main(String[] args) {
		
		
//		System.out.println("Enter the no");
//		  Scanner scan = new Scanner(System.in);
//		  int num= scan.nextInt();
//		  if(isArmStrong(num))
//			  System.out.println(num+ " is Arm Strong no");
//		  else
//			  System.out.println(num+ " is not Arm Strong  no");
			  
		System.out.println("Enter the start no");
		Scanner scan = new Scanner(System.in);
		int start= scan.nextInt();


		System.out.println("Enter the end no");
		
		int end= scan.nextInt();
		getArmstrongno(start, end);
		
	}

	private static boolean isArmStrong(int num) {
		// TODO Auto-generated method stub
		
		int rem=0;
	
		int sum=0;
		int org=num;
		
		
		
		while(num>0)
		{
		   rem = num%10;
		 
		   sum = sum+ rem*rem*rem;
		   num=num/10;
		}
		
		System.out.println(sum);
		
		if(sum==org)
		{
			return  true;			
		}
		
		return false;
		
		
		
	
	}
	
	
	static void getArmstrongno(int start,int end)
	{
		ArrayList<Integer> list = new ArrayList<>();
	
		for(int i =start ; i<=end ;i++)
		{
			
			
			int rem=0;
			int sum=0;
			int num=0;
			
			num=i;
		
			while(num>0) {
				  rem = num % 10;
				  sum= sum+ rem*rem*rem;
				  num=num/10;
			}
			
			if(sum==i)
			{
				list.add(sum);
			}
		}
		
		System.out.println(list);
	}

}
