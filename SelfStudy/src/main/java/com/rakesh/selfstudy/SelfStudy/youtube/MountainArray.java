package com.rakesh.selfstudy.SelfStudy.youtube;

public class MountainArray {

	public static void main(String[] args) {
	
	 	            //     0  1   2   3   4   5  6   7  8
	 	int arr[] = { 1, 3 , 4,  6,  8,  9,  7,  5,  2};
	 	            //                                                       
	 	System.out.println(peakIndexInMountainArray(arr));
	 	

	}

	   public static  int peakIndexInMountainArray(int[] arr) {
	        int start = 0;
	        int end = arr.length - 1;

	        while (start < end) {
	            int mid = start + (end - start) / 2;  // i=4 ,v=8 // i=6 // i=5
	            if (arr[mid] > arr[mid+1]) {   // check 8 > 9
	                // you are in dec part of array
	                // this may be the ans, but look at left
	                // this is why end != mid - 1
	                end = mid;   // 6
	            } else {
	                // you are in asc part of array
	                start = mid + 1; // because we know that mid+1 element > mid element  s i=5 
	            }
	        }
	        // in the end, start == end and pointing to the largest number because of the 2 checks above
	        // start and end are always trying to find max element in the above 2 checks
	        // hence, when they are pointing to just one element, that is the max one because that is what the checks say
	        // more elaboration: at every point of time for start and end, they have the best possible answer till that time
	        // and if we are saying that only one item is remaining, hence cuz of above line that is the best possible ans
	        return start; // or return end as both are =
	    }
}
