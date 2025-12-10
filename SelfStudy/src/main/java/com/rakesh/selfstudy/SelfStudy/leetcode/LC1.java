package com.rakesh.selfstudy.SelfStudy.leetcode;

import java.util.Arrays;
import java.util.HashMap;

public class LC1 {

	        //  Input: nums = [2,7,11,15], target = 9
			//  Output: [0,1]
	public static void main(String[] args) {
		
		int[]  nums = {2,7,11,15};
	  int	target = 9;
		getsmindx(nums,target);

		System.out.println(Arrays.toString(getsmindx(nums,target)));
	}
	
	static int[] getsmindx(int [] nums, int target)
	{
		HashMap<Integer, Integer>maps = new HashMap<>();
		
		
		for(int i=0;i<nums.length;i++)
		{
			
			
			if(maps.containsKey(target-nums[i]))
			{
				
					
					return  new int[]{maps.get(target-nums[i]),i};
				
			}
			else
			{
			
				maps.put(nums[i], i); // (2,0)
			}
		}
		
		return  new int[]{-1,-1};
		
	}

}
