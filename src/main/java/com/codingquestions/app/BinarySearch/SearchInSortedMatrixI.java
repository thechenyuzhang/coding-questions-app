package com.codingquestions.app.BinarySearch;

// Problem:
// Given a 2D matrix that contains integers only, which each row is sorted in an ascending order. The first element of next row is larger than (or equal to) the last element of previous row.

// Given a target number, returning the position that the target locates within the matrix. If the target number does not exist in the matrix, return {-1, -1}.

// Assumptions:

// The given matrix is not null, and has size of N * M, where N >= 0 and M >= 0.
// Examples:

// matrix = { {1, 2, 3}, {4, 5, 7}, {8, 9, 10} }

// target = 7, return {1, 2}

// target = 6, return {-1, -1} to represent the target number does not exist in the matrix.

// Solution:
// TIME: O(log M x N)
// SPACE:  O(1)
public class SearchInSortedMatrixI {
    public int[] search(int[][] matrix, int target) {
        int[] result = { -1, -1 };

        // base case
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return result;
        }

        int rows = matrix.length;
        int columns = matrix[0].length;

        // A row boundary can wrap the column index while the range is still valid.
        long left = 0;
        long right = (long) rows * columns - 1;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            int row = (int) (mid / columns);
            int col = (int) (mid % columns);
            int value = matrix[row][col];
            if (value == target) return new int[] { row, col };
            if (value < target) left = mid + 1;
            else right = mid - 1;
        }
        return result;
    }

}
