class Solution {
    public int countPyramids(int[][] grid) {
        int r = grid.length, c = grid[0].length, total = 0;
        int[][] memo = new int[r][c];
        for (int i = r - 1; i >= 0; i--) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 0) continue;
                memo[i][j] = (i == r - 1 || j == 0 || j == c - 1) ? 1 : 1 + Math.min(memo[i + 1][j], Math.min(memo[i + 1][j - 1], memo[i + 1][j + 1]));
                total += memo[i][j] - 1;
            }
        }
        memo = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 0) continue;
                memo[i][j] = (i == 0 || j == 0 || j == c - 1) ? 1 : 1 + Math.min(memo[i - 1][j], Math.min(memo[i - 1][j - 1], memo[i - 1][j + 1]));
                total += memo[i][j] - 1;
            }
        }
        return total;
    }
}
