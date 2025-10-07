package Binary_Search;

import java.util.Arrays;

public class Sorted2DMatrix {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println(Arrays.toString(search(arr, 5)));
    }

    static int[] binarySearch(int[][] matrix, int row, int cStrt, int cEnd, int target) {
        while (cStrt <= cEnd) {
            int mid = cStrt + (cEnd - cStrt) / 2;
            if (matrix[row][mid] == target) {
                return new int[]{row, mid};
            }
            if (matrix[row][mid] < target) {
                cStrt = mid + 1;
            } else {
                cEnd = mid - 1;
            }
        }
        return new int[]{-1, -1};
    }

    static int[] search(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;   //be caution ,matrix may be empty

        if (rows == 1) {
            return binarySearch(matrix, 0, 0, cols - 1, target);
        }

        int rstart = 0;
        int rEnd = rows - 1;
        int cMid = cols / 2;

        //rin the looop till 2 rows are remaining
        while (rstart < (rEnd - 1)) {    // while this is true it will have more than
            int mid = rstart + (rEnd - rstart) / 2;
            if (matrix[mid][cMid] == target) {
                return new int[]{mid, cMid};
            }
            if (matrix[mid][cMid] < target) {
                rstart = mid;
            } else {
                rEnd = mid;
            }
        }
        // now we have two rows
        //check whether target is in the col of 2 rows
        if (rstart + 1 < rows && matrix[rstart + 1][cMid] == target) {
            return new int[]{rstart + 1, cMid};
        }
        //search in 1st half
        if (target <= matrix[rstart][cMid - 1]) {
            return binarySearch(matrix, rstart, 0, cMid - 1, target);
        }
        //search in 1st half
        if (target >= matrix[rstart][cMid + 1] && target <= matrix[rstart][cols - 1]) {
            return binarySearch(matrix, rstart, cMid + 1, cols - 1, target);
        }
        //search in 1st half
        if (target <= matrix[rstart + 1][cMid - 1]) {
            return binarySearch(matrix, rstart + 1, 0, cMid - 1, target);
        }
        // search in 1st half
        else {
            return binarySearch(matrix, rstart + 1, cMid + 1, cols - 1, target);
        }
    }
}
