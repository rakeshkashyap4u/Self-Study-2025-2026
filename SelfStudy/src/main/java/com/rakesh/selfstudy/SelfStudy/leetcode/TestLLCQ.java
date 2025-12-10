package com.rakesh.selfstudy.SelfStudy.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestLLCQ {

	public static void main(String[] args) {

		int[] nums = { 2, 5, 7, 1, 6, 9, 8, 3, 4 };

		int[] nums1 = { 2, 7, 0, 1, 6, 9, 8, 3, 4 };
		int[] nums2 = { 2, 7, 5, 1, 6, 9, 8, 4 };

		int[] nums3 = {  6,   4   ,   5  ,   7,  8 , 1  };
		
		int[]  nums4 = { 3 , 2 ,4 ,3 ,1};
		
		int[]  nums5 = { 3 , 2 ,5 ,3 ,1};
		
		int[]  nums6 = { 3 , 4 ,-1  ,1};
	
		cyclicSort(nums);
		System.out.println("Sorted Array is  "+Arrays.toString(nums));
		getmissinnostartformzero(nums1);
		getmissinnostartformone(nums2);

		getmissinnumbers(nums3);
		
		getDuplicatenumber(nums4);
		System.out.println("Duplicate no is  "+getDuplicatenumber(nums4));
		
		getMiniumPostivenum(nums6);
		System.out.println(Arrays.toString(nums6));
		
                    int[] numse = getmissingandduplicatenumber(nums5);
                    System.out.println(Arrays.toString(numse));
	}

	private static void getMiniumPostivenum(int[] arr) {
	
		          int i=0;
		          int n = arr.length;
		          while( i < n)
		          {
		        	  int cindx = arr[i]-1;
		        	  if(arr[i] > 0 && arr[i] <= n &&  arr[i]  >=0  && arr[i] != arr[cindx])
		        	  {
		        		  swapit(arr, i, cindx);
		        	  }
		        	  else
		        	  {
		        		  i++;
		        	  }
		          }
		          
		          System.out.println(Arrays.toString(arr));
		  
		          for(int j=0 ; j < n ; j++)
		          {
		        	
		        		  if(arr[j] != j+1)
		        		  {
		        			  System.out.println("Missing mininum postive no is "+(j+1));
		        			  break;
		        		  }
		        	  
		          }
		
	}

	private static int[]  getmissingandduplicatenumber(int[] arr) {
		
		    int i =0;
		    
		    while( i  < arr.length)
		    {
		    	
		    	if(arr[i] != i+1)
		    	{
		    		int correctIndx = arr[i]-1;
		    		
		    		if( arr[i]  != arr[correctIndx])
		    		{
		    			swapit(arr , i , correctIndx);
		    		}
		    		else
		    		{
		    			return new int[] { arr[i] , arr[i]+1};
		    		}
		    		
		    	}
		    	else
		    	{
		    		i++;
		    	}
		    	
		    }
		
		    return new int[] { };
	}

	private static int getDuplicatenumber(int[] arr) {
	
		
		 int i=0;
		 
		 while(i < arr.length)
		 {
			    if(arr[i] != i+1)
			    {
			    	
			    	int correctIndex = arr[i]-1;
			    	
			    	if(arr[i]  != arr[correctIndex])
			    	{
			    		swapit(arr , i ,correctIndex);
			    	}
			    	else
			    	{
			    		return arr[i];
			    	}
			    	
			    }
			    else
			    {
			    	i++;
			    }
			 
			 
		 }
		return i;
		 
		
	}

	private static void getmissinnostartformone(int[] arr) {

		int i = 0;
		int n = arr.length;

		while (i < arr.length) {
			int ci = arr[i] - 1;
			if (arr[i] >= 1 && arr[i] <= n && arr[i] != arr[ci])

			{
				swapit(arr, i, ci);
			} else {
				i++;
			}
		}

		for (int j = 0; j < n; j++) {

			if (arr[j] != j + 1) {
				System.out.println("Missing number = " + (j + 1));
				break;
			}
		}

	}

	private static void getmissinnostartformzero(int[] arr) {

		int i = 0;
		int n = arr.length;

		while (i < arr.length) {
			int correctIndex = arr[i];

			if (arr[i] < n && arr[i] != arr[correctIndex]) {
				swapit(arr, i, correctIndex);
			} else {
				i++;
			}

		}

		for (int j = 0; j < arr.length; j++) {

			if (arr[j] != j) {
				System.out.println("Missing no start form 0 is : "+j);
				break;
			}
		}

	}

	private static void cyclicSort(int[] nums) {

		int i = 0;

		while (i < nums.length) {
			int correctIndex = nums[i] - 1;

			if (nums[i] != nums[correctIndex]) {
//			int  temp = nums[i];
//			 nums[i] =nums[correctIndex];
//			nums[correctIndex]= temp;
				swapit(nums, i, correctIndex);

			} else {
				i++;
			}

		}

	}

	private static void swapit(int[] arr, int first, int second) {

		int temp = arr[first];
		arr[first] = arr[second];
		arr[second] = temp;
	}

	private static void getmissinnumbers(int[] nums)

	{
		int i = 0;
		int n = nums.length;

		while (i < n) {

			int correctIndex = nums[i] - 1;

			if (nums[i] >= 1 && nums[i] <= n && nums[i] != nums[correctIndex]) {
				swapit(nums, i, correctIndex);
			}

			else {

				i++;
			}
		}

		List<Integer> ans = new ArrayList<>();
		for (int index = 0; index < nums.length; index++) {

			if (nums[index] != index + 1) {
				ans.add(index+1);

			}
		}
		System.out.println(ans);
	}


}
