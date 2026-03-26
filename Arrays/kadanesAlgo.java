//Kadane's Algorithm : Maximum Subarray Sum in an Array
//
//
//        36
//
//Problem Statement: Given an integer array nums, find the subarray with the largest sum and return the sum of the elements present in that subarray.
//
//A subarray is a contiguous non-empty sequence of elements within an array.

import java.util.*;

public class kadanesAlgo {
    public static int maxSubArray(int[] nums) {
        long maxi = Long.MIN_VALUE;
        long sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];

            if (sum > maxi) {
                maxi = sum;
            }

            if (sum < 0) {
                sum = 0;
            }
        }

        return (int) maxi;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Input elements
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }


        int maxSum = kadanesAlgo.maxSubArray(arr);

        System.out.println("Maximum subarray sum is: " + maxSum);

        sc.close();
    }


}
