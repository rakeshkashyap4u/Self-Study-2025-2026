package com.rakesh.selfstudy.SelfStudy.sorting;

import java.util.Arrays;

public class CyclicSort {

	public static void main(String[] args) {
		  
		                     // 0      1     2    3    4      5     6    7   8    9
		int [] nums = {7   ,5 ,  10  ,  6  ,  3  ,  1  ,  8  ,  9 ,  2   ,4};
		                   //   1   2     3       4    5     6     7     8   9    10
	cyclicsort(nums);
	System.out.println(Arrays.toString(nums));
	

	}

	private static void cyclicsort(int[] nums) {
		
	
		 int i = 0;
		    while (i < nums.length) {
		    	
		        int correctIndex = nums[i] - 1;  // 6
		          //nums[0]=7 
		       
		        if (nums[i] != nums[correctIndex]) {
		            // swap nums[i] with nums[correctIndex]
		            int temp = nums[i];  
		            nums[i] = nums[correctIndex]; 
		            nums[correctIndex] = temp;
		        } else {
		            i++;  // move forward only if the number is already correct
		        }
		    }

}
}
