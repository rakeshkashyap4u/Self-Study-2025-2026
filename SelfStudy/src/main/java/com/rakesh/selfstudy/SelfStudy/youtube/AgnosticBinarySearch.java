package com.rakesh.selfstudy.SelfStudy.youtube;

import java.util.Scanner;

public class AgnosticBinarySearch {

    public static void main(String[] args) {

     //    int[] arr = {1, 2, 3, 5, 10, 34, 48, 54, 62};
        int[] arr = {62, 54, 48, 34, 10, 5, 3, 2, 1};
        System.out.println("Enter the number: ");
        Scanner scan = new Scanner(System.in);
        int target = scan.nextInt();

        int result = agnosticBinarySearch(arr, target);

        if (result != -1)
            System.out.println("Found at index: " + result);
        else
            System.out.println("Not Found");
    }

    private static int agnosticBinarySearch(int[] arr, int target) {

        int start = 0;
        int end = arr.length - 1;

        boolean asc = arr[start] < arr[end];  // direction detect

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] == target)
                return mid;

            if (asc) { // ascending sorted
                if (target < arr[mid])
                    end = mid - 1;
                else
                    start = mid + 1;

            } else { // descending sorted
                if (target > arr[mid])
                    end = mid - 1;
                else
                    start = mid + 1;
            }
        }

        return -1; // not found
    }
}
