package com.rakesh.selfstudy.SelfStudy;

import java.util.Scanner;

public class Basics {
	

	public static void main(String[] args) {
		
		System.out.println("Enter the no");
		  Scanner scan = new Scanner(System.in);
		  int num= scan.nextInt();
//		  if(isArmStrong(num))
//			  System.out.println(num+ " is Arm Strong no");
//		  else
//			  System.out.println(num+ " is not Arm Strong  no");
			  
		  
		  reverseNum(num);
		
		
	}
	
	
	static boolean isPrime(int n)
	{
	    if(n <= 1)
	    {
	        return false; // correct
	    }

	 
	    
	    for (int i = 2; i * i <= n; i++) {
	        if (n % i == 0) {
	            return false;   // Divisible → NOT PRIME
	        }
	    }

	    return true; 
//	   int c = 2;
//	    while(c * c <= n)
//	    {
//	    	System.out.println("c="+c);
//	    	System.out.println("c2="+(c*c));
//	    	System.out.println("n="+n);
//	        if(n % c == 0)
//	        {
//	        	System.out.println("return false");
//	            return false;
//	        }
//	        c++;
//	    }
	  //  System.out.println("return true");
	 //   return true; // direct return
	}

	static boolean isArmStrong(int a)
	{
		int o=a;
		int sum=0;
		 while(a > 0)
		 {
			 int rem = a % 10;
			 System.out.println("rem ="+rem);
			 System.out.println(" a b4="+a);
			 a = a/10;
			 System.out.println("a ="+a);
			 sum= sum + rem*rem*rem;
			 System.out.println("sum ="+sum);
		 }
		 System.out.println("-----------------");
		return sum==o;
	}
	

	static void reverseNum(int num)
	{
	int temp=0;
	
		while(num >0)
		{
			int rem = num%10;
			System.out.println("rem= "+rem);
			System.out.println("temp b4 ="+temp);
			temp = temp * 10 + rem;
			System.out.println("temp ="+temp);
			System.out.println("num b4 ="+num);
			num=num/10;
			System.out.println("num = "+num);
			System.out.println("------------------------------------");
		}
		 System.out.println("Reversed Number = " + temp);
	}
	
}


