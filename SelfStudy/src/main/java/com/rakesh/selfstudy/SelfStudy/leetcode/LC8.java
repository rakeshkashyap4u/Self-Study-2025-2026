package com.rakesh.selfstudy.SelfStudy.leetcode;

import java.util.ArrayList;
import java.util.List;

public class LC8 {

	public static void main(String[] args) {
	                   //   0       1      2      3    4      5    6    7
		int[]  arr = { 4   ,   3    , 2    , 7  , 8   ,  2   ,3  ,  1};
                      //      7      3     2      4

getduplicateno(arr);


	}

	private static void  getduplicateno(int[] arr) {
	
		       int i=0;
		       
		       ArrayList<Integer> list = new ArrayList<>();
		      
		       while( i < arr.length)
		 
		       {
		    	   
		    	
		    		   int correctIndex = arr[i]-1;
		    		   
		    		   if(arr[i] != arr[correctIndex])
		    		   {
		    			   int temp= arr[i];
		    			   arr[i]= arr[correctIndex];
		    			   arr[correctIndex]=temp;
		    		   }
		    		   else
			    	   {
			    		   i++;
			    	   }
		    		   
		    		
		    	   }
		    	  
		    	   
		    	 	   
		       
		       List<Integer> ans = new ArrayList<>();
		        for (int index = 0; index < arr.length; index++) {
		            if (arr[index] != index+1) {
		                ans.add(arr[index]);
		            }
		        }
		        System.out.println(ans);
		  
		
		       
			 
	}

}
