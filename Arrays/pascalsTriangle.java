//118. Pascal's Triangle
//Solved
//        Easy
//Topics
//premium lock icon
//        Companies
//Given an integer numRows, return the first numRows of Pascal's triangle.
//
//In Pascal's triangle, each number is the sum of the two numbers directly above it as shown:
//
//
//
//
//Example 1:
//
//Input: numRows = 5
//Output: [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
//Example 2:
//
//Input: numRows = 1
//Output: [[1]]
//
//
//Constraints:
//
//        1 <= numRows <= 30
//

import java.util.*;

public class pascalsTriangle {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int numRows = sc.nextInt();

        List<List<Integer>> result = generate(numRows);

        System.out.println("Pascal's Triangle:");

        for (List<Integer> row : result) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }

        sc.close();
    }
    public static List<List<Integer>> generate(int numRows){
        List<List<Integer>> mat = new ArrayList<>();
        if(numRows == 0){
            return mat;
        }
        for(int i = 0; i < numRows; i++){
            List<Integer> row = new ArrayList<>();
            for(int j = 0; j <= i; j++){
                if(j == 0 || j == i){
                    row.add(1);
                }
                else{
                    int val = mat.get(i-1).get(j-1) +  mat.get(i-1).get(j);
                    row.add(val);
                }
            }
            mat.add(row);
        }
        return mat;
    }

}
