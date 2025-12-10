package com.rakesh.selfstudy.SelfStudy.leetcode;

import java.util.Arrays;

public class LC2 {

	public static void main(String[] args) {
		
		int[] nums1= {1,3};
		int[] nums2= {2};
		findMedianSortedArrays(nums1,nums2);
		System.out.println(findMedianSortedArrays(nums1,nums2));
	}
	
	
	static double findMedianSortedArrays(int[] A, int[] B) {
	    int n = A.length, m = B.length;
	    int[] C = new int[n + m];
	    int i = 0, j = 0, k = 0;

	    while (i < n && j < m) {
	        if (A[i] < B[j])  //phle check karo a ka a[i] or b[j] me jo bada hoga usko c me dalo or usko aage badha do 
	        	{
	        	C[k++] = A[i++];
	        	}
	        	
	        else C[k++] = B[j++];
	    }
	    while (i < n) C[k++] = A[i++];
	    while (j < m) C[k++] = B[j++];

	    int size = n + m;
	    if (size % 2 == 1)
	        return C[size / 2];
	    else
	        return (C[size/2 - 1] + C[size/2]) / 2.0;
	}
}
