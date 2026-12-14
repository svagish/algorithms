
class Solution {
    public int countPyramids(int[][] grid) {
        int total = countInversePyramids(grid);
        swapRowsFromEnds(grid);
        total += countInversePyramids(grid);
        return total;
    }

    private int countInversePyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] memo = new int[m][n];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        int count = 0;
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n - 1; c++) {
                if (grid[r][c] == 1) {
                    int h = invHeight(r, c, grid, memo);
                    if (h > 1) {
                        count += h - 1;
                    }
                }
            }
        }
        return count;
    }

    private int invHeight(int i, int j, int[][] grid, int[][] memo) {
        int n = grid[0].length;
        if (i < 0 || j < 0 || j >= n || grid[i][j] == 0) {
            return 0;
        }
        if (memo[i][j] != -1) {
            return memo[i][j];
        }
        if (i == 0 || grid[i - 1][j] == 0) {
            return memo[i][j] = 1;
        }

        int left = invHeight(i - 1, j - 1, grid, memo);
        int right = invHeight(i - 1, j + 1, grid, memo);
        return memo[i][j] = 1 + Math.min(left, right);
    }

    public void swapRowsFromEnds(int[][] grid) {
        int top = 0;
        int bottom = grid.length - 1;

        while (top < bottom) {
            int[] temp = grid[top];
            grid[top] = grid[bottom];
            grid[bottom] = temp;

            top++;
            bottom--;
        }
    }
}