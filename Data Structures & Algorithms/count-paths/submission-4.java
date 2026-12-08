/**
Tabular solution.

start at [0][0] and count all the ways to get [m-1][n-1].

1. definwe subprobkem. -> dp[i] is the number of ways to get to that spot
2. list choices -> left or up to get to that spot. (add)
3. Write the recurrence by combining the choices -> dp[i][j] =  dp[r-1][j] + dfs[r][j-1]. so get to
i we see how to get there from left and right.
4. Identify base cases -> dfs[0][0] = 1. only 1 way to get to [0][0].
*/
class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        dp[0][0] = 1;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i - 1 >= 0) {
                    dp[i][j] += dp[i - 1][j];
                }
                if (j - 1 >= 0) {
                    dp[i][j] += dp[i][j - 1];
                }
            }
        }
        return dp[m - 1][n - 1];
    }
}
