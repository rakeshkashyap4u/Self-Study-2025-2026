package com.rakesh.selfstudy.SelfStudy.youtube;

import java.util.Arrays;
import java.util.Scanner;

public class FacebookQuestionDSA {

	public static void main(String[] args) {
		
		// return start and end of postion of given number
	                    // 0 1  2  3  4  5  6  7  8  9  10
	    int[] arr = {1, 1, 2,  4, 4, 4, 4, 4, 5, 8, 8};
	//	  int[] arr = {1, 2, 3, 5, 10, 34, 48, 54, 62};
	    int ans[]= new int [2];
		  
			   System.out.println("Enter the number: ");
			  Scanner scan = new Scanner(System.in);
		        int target = scan.nextInt();

		        ans[0] = getstartandend(arr, target,true);
		        ans[1] = getstartandend(arr, target,false);
		     
		        System.out.println(" postion ="+Arrays.toString(ans));
	}

	private static int getstartandend(int[] arr, int target, boolean findfirst) {
		
		int start=0;
		int end= arr.length-1;
		// target 4
	
		int ans=-1;
		
		while(start <=end)
		{
			int mid = (start+end)/2;
			
			 if(target < arr[mid])
				  end = mid - 1;
			else if(target > arr[mid])
				  start = mid +1;
           else
           {
           	ans=mid;
            if(findfirst)
            {
            	end=mid-1;
            }
            else
            {
            	start=mid+1;
            }
				
           }
				 
		}
			
		
		
		return ans;
	}

}
