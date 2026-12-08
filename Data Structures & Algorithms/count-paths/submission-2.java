/**
Tabular solution.

Top down -start at [0][0] and count all the ways to get [m-1][n-1].

1. definwe subprobkem. -> dp[i] is the number of ways to get to that spot
2. list choices -> left or up to get to that spot. (add)
3. Write the recurrence by combining the choices -> dp[i][j] =  dp[r-1][j] + dfs[r][j-1]. so get to
i we see how to get there from left and right.
4. Identify base cases -> dfs[0][0] = 1. only 1 way to get to [0][0].
*/
class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp =
            new int[m][n]; // everything should be 0 by default which is okay if we go over twice
        dp[0][0] = 1;
        Arrays.fill(dp[0], 1);
        for (int i = 1; i < m; i++) {
            dp[i][0] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[m - 1][n - 1];
    }
}
