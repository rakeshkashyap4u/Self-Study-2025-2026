package com.rakesh.selfstudy.SelfStudy.array;

public class SecondLargest {

	 public static void main(String[] args) {

	        int[] arr = {20, 23, 11, 5, 10, 34, 18, 94, 32};

	        int max = Integer.MIN_VALUE;
	        int secondMax = Integer.MIN_VALUE;

	        for (int num : arr) {
	        
	        	System.out.println(num>max);
	            if (num > max) {
	                secondMax = max;
	                max = num;
	            } else if (num > secondMax && num != max) {
	                secondMax = num;
	            }
	        }

	        System.out.println("Second Largest Number: " + secondMax);
	    }		
	
	
		}

	
