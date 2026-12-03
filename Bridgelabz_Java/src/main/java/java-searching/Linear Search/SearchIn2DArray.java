/*
 * Program     : Linear Search in an Unsorted 2D Array
 * Description : Scans a two-dimensional integer grid row by row to find the
 *               (row, column) coordinates of a target value, returning {-1, -1} if missing.
 * Author      : Ashish Srivastava
 * Date        : 13/10/2026
 */

import java.util.Arrays;

public class SearchIn2DArray {

    // Traverses every row and column of the grid to locate the target value
    public static int[] findInGrid(int[][] grid, int target) {
        // Handle null or empty 2D arrays safely
        if (grid == null || grid.length == 0) {
            return new int[]{-1, -1};
        }

        // Outer loop moves through each row
        for (int row = 0; row < grid.length; row++) {
            // Skip any null row reference in jagged arrays
            if (grid[row] == null) {
                continue;
            }

            // Inner loop inspects every column within the current row
            for (int col = 0; col < grid[row].length; col++) {
                // Return coordinates as soon as the target is matched
                if (grid[row][col] == target) {
                    return new int[]{row, col};
                }
            }
        }

        // Target does not exist in the 2D array
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        // Sample unsorted 3x4 integer matrix
        int[][] matrix = {
            {23, 11, 56, 8},
            {44, 79, 15, 92},
            {61, 37, 28, 5}
        };

        int existingTarget = 79;
        int missingTarget = 100;

        // Search for a number present inside the matrix
        int[] coords = findInGrid(matrix, existingTarget);
        System.out.println("Coordinates of " + existingTarget + ": " + Arrays.toString(coords));

        // Search for a number absent from the matrix
        int[] absentCoords = findInGrid(matrix, missingTarget);
        System.out.println("Coordinates of " + missingTarget + ": " + Arrays.toString(absentCoords));
    }
}
