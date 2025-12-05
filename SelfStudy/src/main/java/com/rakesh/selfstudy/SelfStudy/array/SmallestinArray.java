package com.rakesh.selfstudy.SelfStudy.array;

public class SmallestinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] arr = {20,23,1,10,34,18,94,32};
		
		int min= Integer.MAX_VALUE;
		
		for(int num : arr)
		{
			if(min < num)
			{
				min=num;
			}
		}
		
		System.out.println("Maximum no in aaray is "+min);

	}

}
