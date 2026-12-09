class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int left = 0;
        int right = matrix.length * matrix[0].length - 1;

        while (left <= right) {
            int mid = (right - left) / 2 + left;
            int row = mid / matrix[0].length;
            int col = mid % matrix[0].length;
            int value = matrix[row][col];

            if (target == value) {
                return true;
            } else if (target < value) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return false;
    }
}
