package com.rakesh.selfstudy.SelfStudy.youtube;

import java.util.HashMap;
import java.util.Scanner;

public class AarrayTask1 {

	public static void main(String[] args) {
		
		
		System.out.println(" this is the array :  {1, 2, 3, 5, 10, 34, 48, 54, 62}");
		System.out.println("Enter the  sum ");
		Scanner scan = new Scanner(System.in);
		int sum= scan.nextInt();
		
		//int[][] ar = new int[][] { {1,2}, {3,4} };
		              // 0   1  2  3   4   5    6    7   8
	    int[] arr = {1, 2, 3, 5, 10, 34, 48, 54, 62};
	    HashMap<Integer, Integer> map = new HashMap<>();
	    
	   
	    
	    for(int i=0; i  < arr.length ; i++)
	    {
	    	// a[i]=1;
	    	// target = 55-1;
	    	int target = sum- arr[i];
	    	 if (map.containsKey(target)) {
	                System.out.println("Pair Found: {" + arr[i] + " , " + target + "}");
	                System.out.println("Indices: " + i + " , " + map.get(target));
	                return;  // Stop once first pair is found
	            }
	    	else
	    	{
	    		map.put(arr[i], i);
	    	}
	    
	    }


	}

}
