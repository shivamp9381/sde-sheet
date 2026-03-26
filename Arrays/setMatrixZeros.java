//73. Set Matrix Zeroes
//        Solved
//Medium
//        Topics
//premium lock icon
//        Companies
//Hint
//Given an m x n integer matrix matrix, if an element is 0, set its entire row and column to 0's.
//
//You must do it in place.
//
//
//
//        Example 1:
//
//
//Input: matrix = [[1,1,1],[1,0,1],[1,1,1]]
//Output: [[1,0,1],[0,0,0],[1,0,1]]
//Example 2:
//
//
//Input: matrix = [[0,1,2,0],[3,4,5,2],[1,3,1,5]]
//Output: [[0,0,0,0],[0,4,5,0],[0,3,1,0]]
//
//
//Constraints:
//
//m == matrix.length
//n == matrix[0].length
//1 <= m, n <= 200
//        -231 <= matrix[i][j] <= 231 - 1
//
//
//Follow up:
//
//A straightforward solution using O(mn) space is probably a bad idea.
//A simple improvement uses O(m + n) space, but still not the best solution.
//Could you devise a constant space solution?


import java.util.*;

public class setMatrixZeros {

    public static void main(String[] args) {
        setMatrixZeros obj = new setMatrixZeros();

        int[][] matrix = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        System.out.println("Original Matrix:");
        printMatrix(matrix);

        obj.setZeroes(matrix);

        System.out.println("\nMatrix after setting zeroes:");
        printMatrix(matrix);
    }

    public void setZeroes(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        List<int[]> zeros = new ArrayList<>();

        // Step 1: store positions of zeroes
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == 0) {
                    zeros.add(new int[]{i, j});
                }
            }
        }

        // Step 2: mark rows and columns
        for (int[] pos : zeros) {
            int r = pos[0];
            int c = pos[1];

            for (int i = 0; i < rows; i++) {
                matrix[i][c] = 0;
            }
            for (int j = 0; j < cols; j++) {
                matrix[r][j] = 0;
            }
        }
    }

    // Helper function to print matrix
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}