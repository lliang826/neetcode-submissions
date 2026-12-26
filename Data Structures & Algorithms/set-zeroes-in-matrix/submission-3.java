class Solution {
    public void setZeroes(int[][] matrix) {
        boolean firstRowZeroes = false;
        boolean firstColumnZeroes = false;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                    if (i == 0) {
                        firstRowZeroes = true;
                    }
                    if (j == 0) {
                        firstColumnZeroes = true;
                    }
                }
            }
        }

        for (int i = 1; i < matrix.length; i++) {
            for (int j = 1; j < matrix[0].length; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        if (firstRowZeroes) {
            for (int i = 0; i < matrix[0].length; i++) {
                matrix[0][i] = 0;
            }
        }

        if (firstColumnZeroes) {
            for (int i = 0; i < matrix.length; i++) {
                matrix[i][0] = 0;
            }
        }
    }
}

/*

0   1
1   1

1   2   3   4
5   0   7   8
0   10  11  12
13  14  15  0

0   0   3   0
0   0   0   0
0   0   0   0
0   0   0   0
*/