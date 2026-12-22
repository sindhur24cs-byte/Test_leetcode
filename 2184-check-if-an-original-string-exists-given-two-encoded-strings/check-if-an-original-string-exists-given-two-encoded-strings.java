class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        Boolean[][][] memo = new Boolean[n + 1][m + 1][2000];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n = s1.length(), m = s2.length();
        if (i == n && j == m) {
            return diff == 0;
        }
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

        // Expand digits in s1 when s1 is not ahead
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val, memo)) {
                    res = true;
                    break;
                }
            }
        }
        // Expand digits in s2 when s2 is not ahead
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val, memo)) {
                    res = true;
                    break;
                }
            }
        }
        // Both are letters (or at end of one string)
        else if (diff == 0) {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        } else if (diff > 0) {
            if (j < m) {
                res = dfs(s1, s2, i, j + 1, diff - 1, memo);
            }
        } else { // diff < 0
            if (i < n) {
                res = dfs(s1, s2, i + 1, j, diff + 1, memo);
            }
        }

        return memo[i][j][diff + 1000] = res;
    }
}