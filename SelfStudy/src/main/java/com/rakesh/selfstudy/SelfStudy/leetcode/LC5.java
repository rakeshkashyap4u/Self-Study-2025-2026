package com.rakesh.selfstudy.SelfStudy.leetcode;

public class LC5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		                    // 0    1     2    3    4   5   6   7    8
		int[] nums = {     7   , 5,   0  , 2,   9,  3,   6,   1 , 4  };
		                  
		
		   
	//	int[] nums=  {3  ,1  ,  0};
		
		
		getmissinginCyclicSort(nums);

		System.out.println(getmissinginCyclicSort(nums));
	}

	private static int  getmissinginCyclicSort(int[] nums) {
		
		int i=0;
		 int n = nums.length;
		while(i < nums.length)
		{
			int correctIndex = nums[i]; //3
		
			
			  if (nums[i] < n && nums[i] != nums[correctIndex]) 
			{
				int temp= nums[i];  //3
				nums[i]= nums[correctIndex];
				nums[correctIndex]=temp;
			
			}
			
			else
			{
				i++;
			}
		}
		
		 for (i = 0; i < n; i++) {
		        if (nums[i] != i) {
		            return i;
		        }
		    }
		 
		return i;
		
		
	}
	
	

}
