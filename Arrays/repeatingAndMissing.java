//Find the repeating and missing numbers
//
//
//18
//
//Problem Statement: Given an integer array nums of size n containing values from [1, n] and each value appears exactly once in the array, except for A, which appears twice and B which is missing.
//Return the values A and B, as an array of size 2, where A appears in the 0-th index and B in the 1st index.
//
//Note: You are not allowed to modify the original array.
//
//        Examples
//Example 1:
//Input:
//nums = [3, 5, 4, 1, 1]
//Output:
//        [1, 2]
//Explanation:
//        1 appears twice in the array, and 2 is missing from the array. So the output is [1, 2].
//
//Example 2:
//Input:
//nums = [1, 2, 3, 6, 7, 5, 7]
//Output:
//        [7, 4]
//Explanation:
//        7 appears twice in the array, and 4 is missing from the array. So the output is [7, 4].

import java.util.HashMap;

public class repeatingAndMissing {
    public static void main(String[] args) {
        int[] nums = {3, 5, 4, 1, 1};

        int[] ans = repeatingAndMissing(nums);

        System.out.println("Repeating: " + ans[0]);
        System.out.println("Missing: " + ans[1]);
    }

    static int[] repeatingAndMissing(int[] nums) {
        int n = nums.length;
        int[] freq = new int[n + 1];
        int[] res = new int[2];

        for (int num : nums) {
            freq[num]++;
        }

        for (int i = 1; i <= n; i++) {
            if (freq[i] == 2) res[0] = i;
            if (freq[i] == 0) res[1] = i;
        }

        return res;
    }
}