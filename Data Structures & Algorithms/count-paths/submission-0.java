/**
Top down -start at [m-1][n-1] and count all the ways to [0][0].  Why?
because thats the overlapping subproblems. the number of ways to get to [m-1][n-1], is built on the number of ways to get to [m-2][n-1], etc.

1. definwe subprobkem. -> dp[i] is the number of ways to get to that spot
2. list choices -> down or right. (in top-down), its left or up.
3. Write the recurrence by combining the choices -> dfs[i] = dfs [r-1][j] + dfs[r][j-1]
4. Identify base cases -> dfs[0][0] = 1. only 1 way to get to [0][0]
*/
class Solution {
    int[][] memo;
    public int uniquePaths(int m, int n) {
        memo = new int[m][n];
        return paths(m-1, n-1);
    }

    // we start at the end and see how many ways we can get there by solving its subproblems first..
    private int paths(int row, int col){
        if (row < 0 || col < 0){
            return 0;
        }
        
        if (memo[row][col] != 0){
            return memo[row][col];
        }
        
        if (row == 0 && col == 0){
            return 1;
        }
        memo[row][col] = paths(row -1, col) + paths(row, col -1);
        return memo[row][col];
    }
}
