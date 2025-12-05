package com.rakesh.selfstudy.SelfStudy.youtube;

import java.util.Scanner;

public class GetElement {

    public static void main(String[] args) {

       // int[] arr = {1, 2, 3, 5, 10, 34, 48, 54, 62};
        int[] arr = {62,54,48,34,10,5,3,2,1};
        System.out.println("Enter the  number  ");
		Scanner scan = new Scanner(System.in);
		int target= scan.nextInt();
      //  int target = 48;
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            

            if (arr[mid] == target) {
                System.out.println("Target found at index " + mid);
                return;
            }
            else if (arr[mid] < target) {
            
            	
                low = mid + 1;
            
            }
            else {
            	
                high = mid - 1;
            }
        }

        System.out.println("Target not found!");
    }
}
