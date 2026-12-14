class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;

        // 1. Normal pyramids (apex at top: r, c -> expands downward to r + 1)
        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r + 1 < m && c - 1 >= 0 && c + 1 < n) {
                        int minSub = Math.min(dp[r + 1][c - 1], Math.min(dp[r + 1][c], dp[r + 1][c + 1]));
                        dp[r][c] = 1 + minSub;
                    } else {
                        dp[r][c] = 1;
                    }
                    if (dp[r][c] > 1) {
                        ans += dp[r][c] - 1;
                    }
                }
            }
        }

        // 2. Inverse pyramids (apex at bottom: r, c -> expands upward to r - 1)
        int[][] inv = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r - 1 >= 0 && c - 1 >= 0 && c + 1 < n) {
                        int minSub = Math.min(inv[r - 1][c - 1], Math.min(inv[r - 1][c], inv[r - 1][c + 1]));
                        inv[r][c] = 1 + minSub;
                    } else {
                        inv[r][c] = 1;
                    }
                    if (inv[r][c] > 1) {
                        ans += inv[r][c] - 1;
                    }
                }
            }
        }

        return ans;
    }
}