//56. Merge Intervals
//        Medium
//        Topics
//        premium lock icon
//        Companies
//        Given an array of intervals where intervals[i] = [starti, endi], merge all overlapping intervals, and return an array of the non-overlapping intervals that cover all the intervals in the input.
//
//
//
//        Example 1:
//
//        Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
//        Output: [[1,6],[8,10],[15,18]]
//        Explanation: Since intervals [1,3] and [2,6] overlap, merge them into [1,6].
//        Example 2:
//
//        Input: intervals = [[1,4],[4,5]]
//        Output: [[1,5]]
//        Explanation: Intervals [1,4] and [4,5] are considered overlapping.
//        Example 3:
//
//        Input: intervals = [[4,7],[1,4]]
//        Output: [[1,7]]
//        Explanation: Intervals [1,4] and [4,7] are considered overlapping.
//
//
//        Constraints:
//
//        1 <= intervals.length <= 104
//        intervals[i].length == 2
//        0 <= starti <= endi <= 104

import java.util.*;

class mergeIntervals {
    public static int[][] merge(int[][] intervals) {
        // Step 1: Sort intervals based on start time
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> result = new ArrayList<>();

        // Step 2: Initialize with first interval
        int[] current = intervals[0];
        result.add(current);

        // Step 3: Traverse and merge
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= current[1]) {
                // Overlapping → merge
                current[1] = Math.max(current[1], intervals[i][1]);
            } else {
                // No overlap → add new interval
                current = intervals[i];
                result.add(current);
            }
        }

        // Convert list to array
        return result.toArray(new int[result.size()][]);
    }
    public static void main(String[] args) {

        int[][] intervals1 = {
            {1, 3}, {2, 6}, {8, 10}, {15, 18}
        };

        int[][] result1 = merge(intervals1);

        System.out.println("Merged Intervals 1:");
        printMatrix(result1);

        int[][] intervals2 = {
            {1, 4}, {4, 5}
        };

        int[][] result2 = merge(intervals2);

        System.out.println("\nMerged Intervals 2:");
        printMatrix(result2);
    }

    // Helper method to print 2D array
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
}
