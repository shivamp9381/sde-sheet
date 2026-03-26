//75. Sort Colors
//Solved
//        Medium
//Topics
//premium lock icon
//        Companies
//Hint
//Given an array nums with n objects colored red, white, or blue, sort them in-place so that objects of the same color are adjacent, with the colors in the order red, white, and blue.
//
//We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.
//
//You must solve this problem without using the library's sort function.
//
//
//
//Example 1:
//
//Input: nums = [2,0,2,1,1,0]
//Output: [0,0,1,1,2,2]
//Example 2:
//
//Input: nums = [2,0,1]
//Output: [0,1,2]
//
//
//Constraints:
//
//n == nums.length
//1 <= n <= 300
//nums[i] is either 0, 1, or 2.

import java.util.Arrays;

public class sortColours {
    public static void main(String[] args) {

        int[] nums1 = {2, 0, 2, 1, 1, 0};
        sortColors(nums1);
        System.out.println("Sorted array 1: " + Arrays.toString(nums1));

        int[] nums2 = {2, 0, 1};
        sortColors(nums2);
        System.out.println("Sorted array 2: " + Arrays.toString(nums2));
    }

    public static void sortColors(int[] nums) {
        if (nums == null || nums.length == 0) {
            return;
        }
        int zeros =0, ones = 0, twos = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) { zeros++; }
            if (nums[i] == 1) { ones++; }
            if (nums[i] == 2) { twos++; }
        }
        int index = 0;
        for (int i = 0; i < zeros; i++) { nums[index++] = 0; }
        for (int i = 0; i < ones; i++) { nums[index++] = 1; }
        for (int i = 0; i < twos; i++) { nums[index++] = 2; }
    }
}