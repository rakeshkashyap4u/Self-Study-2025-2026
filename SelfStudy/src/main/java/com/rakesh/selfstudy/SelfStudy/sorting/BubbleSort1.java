package com.rakesh.selfstudy.SelfStudy.sorting;

import java.util.Arrays;

public class BubbleSort1 {

	public static void main(String[] args) {
		
		
		int [] nums = {1,5,8,4,2,9,12,11,10,15,3};
		
		bubblesort(nums);
		
		System.out.println(Arrays.toString(nums));
		
		

	}
	
	
	static void bubblesort(int [] nums)
	{
		
		for(int i=0; i< nums.length ; i++)
		{
			 boolean swapped =false;
			for(int j=i+1; j< nums.length-i; j++)
			{
				if(nums[j] < nums[j-1])
				{
				int temp = nums[j];
				nums[j]=nums[j-1];
				nums[j-1]=temp;
				 swapped=true;
				}
				
			}
			
			if(!swapped)
			{
				break;
			}
			
			
		}
		
		
		
		
		
	}

}
