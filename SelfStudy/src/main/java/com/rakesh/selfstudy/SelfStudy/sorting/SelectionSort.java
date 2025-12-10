package com.rakesh.selfstudy.SelfStudy.sorting;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {
		
		int [] nums = {1,5,8,4,2,9,3,11,10,12,15};
		
		selectionsort(nums);
		
		System.out.println(Arrays.toString(nums));
		
		

	}
	
	static void selectionsort(int [] nums )
	{
		for(int i=0; i< nums.length;i++)
		{
			int lastIndex = nums.length-i-1;
		
			int maxnumindex= maxnoindex(nums,0,lastIndex);
			
			swap(nums,maxnumindex,lastIndex);
			
		}
	}
	
	
	static int maxnoindex(int [] arr , int start,int end)
	{
		int maxno= arr[0];
		int indexno=0;
		for(int i=start; i<=end;i++)
		{
			if(maxno < arr[i])
			{
				maxno=arr[i];
				indexno=i;
			}
		}
		
		return indexno;
		
	}
	
	 static void swap(int [] arr,int maxnoindex, int lastindex)
	 {
		 int temp = arr[lastindex];
		 arr[lastindex] = arr[maxnoindex];
		 arr[maxnoindex]=temp;
		 
	 }
	 
	 
	

}
