package com.rakesh.selfstudy.SelfStudy.youtube;

import java.util.Scanner;

public class GoogleAzamonDSQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		                //       0   1   2  3  4  5  6   7
		int nums [] = {  4,  5,  6, 7 ,8, 0,  1, 2};
	  	  System.out.println("Enter the  number  ");
	  		Scanner scan = new Scanner(System.in);
	  		int target= scan.nextInt();
		int pivot = pivotInMountainArray(nums);
		System.out.println("pivot item index is "+pivot);
		
//		int firsttry = getnumberIndex(nums,target,0,pivot);
//		System.out.println("firsttry "+firsttry);
//		if(firsttry!=-1)
//		{
//			System.out.println("Index of  "+target+" is  "+firsttry);
//		}
//		else
//		{
//			firsttry=getnumberIndex(nums,target,pivot+1,nums.length);
//			System.out.println("here Index of  "+target+" is  "+firsttry);
//		}
	
		
	    
	}
	

	
	
	   public static  int pivotInMountainArray(int[] arr) {
	        int start = 0;
	        int end = arr.length - 1;

	        while (start < end) {
	            int mid = start + (end - start) / 2;  
	            System.out.println("start ="+start);
	            System.out.println("end ="+end);

	            System.out.println("arr[mid] ="+arr[mid] );
	            System.out.println("arr[mid+1] ="+arr[mid+1] );
	            System.out.println("arr[mid] > arr[mid+1] ="+(arr[mid] < arr[mid+1]));
	            if (arr[mid] < arr[mid+1]) {   
	              
	                end = mid;   // 6
	            } else {
	                // you are in asc part of array
	                start = mid + 1; // because we know that mid+1 element > mid element  s i=5 
	            }
	        }
	        // in the end, start == end and pointing to the largest number because of the 2 checks above
	        // start and end are always trying to find max element in the above 2 checks
	        // hence, when they are pointing to just one element, that is the max one because that is what the checks say
	        // more elaboration: at every point of time for start and end, they have the best possible answer till that time
	        // and if we are saying that only one item is remaining, hence cuz of above line that is the best possible ans
	        return start; // or return end as both are =
	    }
	   public static  int getnumberIndex(int arr[], int target,int start,int end)
	   {
		 System.out.println("start ="+start);
		 System.out.println("end ="+end);
		   while(start <= end)
		   {
			   int mid= (start+end)/2;
			   
			   if(target== arr[mid])
			   {
				   return mid;
			   }
			   else if( target  <arr[mid] )
			   {
				  start=start+1;
			   }
			   else
			   {
				   end=mid-1;
			   }
		   }
		   
		return target;
		   
	   }
	   
	 

}

