package com.rakesh.selfstudy.SelfStudy.leetcode;

public class LC7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		              //   0  1   2   3  4
		int[]  arr = { 1 , 3 ,4 ,2 ,2};
		               //   1   4   3  2  2
		              //    1    2   3  4  2
		
		getduplicateno(arr);
	
		System.out.println(getduplicateno(arr));

	}

	private static int getduplicateno(int[] arr) {
		
		int i=0;
		
		while(i <arr.length)
		{
		 
			
			if(arr[i] != i+1)
			{
				
				int correctIndex= arr[i]-1;
			if(arr[i]!= arr[correctIndex])
			{
				int temp = arr[correctIndex];  // temp=4
				arr[correctIndex]=arr[i];  //  arr[2]=3
				arr[i]=temp;  // arr[1]=4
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
		return -1;
		
	
	}

}
