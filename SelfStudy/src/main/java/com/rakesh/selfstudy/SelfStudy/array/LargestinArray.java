package com.rakesh.selfstudy.SelfStudy.array;

public class LargestinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] arr = {20,23,11,5,10,34,18,94,32};
		
		int max= Integer.MIN_VALUE;
		
		for(int num : arr)
		{
			if(max < num)
			{
				max=num;
			}
		}
		
		System.out.println("Maximum no in aaray is "+max);

	}

}
