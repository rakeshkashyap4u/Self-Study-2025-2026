package com.rakesh.selfstudy.SelfStudy.numberpractise;

import java.util.Scanner;

public class BinaryToDecimal {

	public static void main(String[] args) {
		
		System.out.println("Enter the Binary no :");

		Scanner scan = new Scanner(System.in);
		int num = scan.nextInt();

		getDecimalfromBinary(num);

	}

	private static void getDecimalfromBinary(int num) {
		
		
		  int rem = 0;
	        int temp = 0;
	        int position = 0;

	        // run until all digits of binary number are processed
	        while (num > 0) {

	            rem = num % 10;     // last digit (0 or 1)
	            num = num / 10;     // remove last digit

	            int power = findPower(position);  // 2^position

	            temp = temp + (rem * power);  // add to result

	            position++;  // go to next bit
	        }
	        
	        System.out.println("Decimal = " + temp);

	}
	
	private static int  findPower(int pow) {
		// TODO Auto-generated method stub
		int fno=1;;  // 2
		
		if(pow==0)
		{
			return 1;
		}
		
		for(int i =1; i <=pow;i++ )
		{
			fno=fno*2; // fno=2*2
		}
		
		return fno;
		
	}
	
	//0*1+1*4+0*8+1*

}
