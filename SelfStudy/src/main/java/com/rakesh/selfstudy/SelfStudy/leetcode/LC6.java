package com.rakesh.selfstudy.SelfStudy.leetcode;

import java.util.ArrayList;
import java.util.List;

public class LC6 {
	
	 public static void main(String[] args) {
		                         //     0       1    2   3    4      5    6   7
			int[] nums = {     4   ,   3  , 2,   7,  8,   2,   3 , 1  };
		                        //     1       10   2    9   3   8     7  4
			                     //     1       10   2   3   9       
			getmiisingnumbers(nums);
			
		 
	}

	private static void  getmiisingnumbers(int[] nums) {
	   
		int i=0;
		
	
		
		while(i < nums.length)
		{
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
			
	
		 List<Integer> ans = new ArrayList<>();
	        for (int index = 0; index < nums.length; index++) {
	            if (nums[index] != index+1) {
	                ans.add(index + 1);
	            }
	        }
	        System.out.println(ans);
		
		
		
	}

}
