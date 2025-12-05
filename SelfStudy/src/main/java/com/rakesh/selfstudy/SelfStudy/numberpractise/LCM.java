package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class LCM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter the first no");
		Scanner scan = new Scanner(System.in);
		int num1= scan.nextInt();
		System.out.println("Enter the second no");
		
		int num2= scan.nextInt();
		
		getLCM(num1,num2);


	}

	private static void getLCM(int num1, int num2) {
		// TODO Auto-generated method stub
		
		int rem= num1;
		int a=num1;
		int b=num2;
		int hcf=0;
		if(num1< num2)
		{
			rem=num2;
			a=num2;
			b=num1;
		}
		while(rem != 0)
		{
			
		 rem = a % b;
		
		 a=b;
		 b=rem;;
		 if(rem==0)
		 {
			 System.out.println("GCD of "+num1+" and "+num2 +" is"+a);
			 hcf=a;
		 }
		}
		
		int lcm = (num1*num2)/hcf;
		System.out.println("LCM of  "+num1+" and "+num2+ " is "+lcm);
		
	}

}
