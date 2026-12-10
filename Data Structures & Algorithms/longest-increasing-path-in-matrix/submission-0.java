/**
question is DFS on grid and 2d DP memo.
DFS part: grid traversal plus marking nodes as visited. then undo

2d DP memo: sub problems and choices
How to approach DP:
1. dp[i][j] is the longest path from (i,j). the loongest increasing path at (i,j)
2. choices 4:  go left if inbounds and greater thenan current. etc(graph traversal)
3. dp[i][j] = max(left, right, up, down)
4. base condition = out of bound or in memo or visited

2. (updated) choices: using what learnt from DP. chouce is start or skip. use (i,j) or skip.
    we choose (i,j) if its less than its neighbors, else we skip.
    skip means we start again at different element

*/

class Solution {
    int longestPath = 0;
    int n;
    int m;
    Integer memo[][];
    public int longestIncreasingPath(int[][] matrix) {
        n = matrix.length;
        m = matrix[0].length;
        memo = new Integer[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                longestPath = Math.max(longestPath,
                    dfs(i, j, Integer.MIN_VALUE, matrix)); // row, col, prevNode val, matrix
            }
        }
        return longestPath;
    }

    private int dfs(int i, int j, int prevVal, int[][] matrix) {
        // boundary check
        if (i < 0 || i >= n || j < 0 || j >= m) {
            return 0;
        }
        // Check whether we can move to this cell
        if (prevVal >= matrix[i][j]) {
            return 0;
        }

        if (memo[i][j] != null) {
            return memo[i][j];
        }

        // choices
        int down = dfs(i + 1, j, matrix[i][j], matrix);
        int up = dfs(i - 1, j, matrix[i][j], matrix);
        int left = dfs(i, j - 1, matrix[i][j], matrix);
        int right = dfs(i, j + 1, matrix[i][j], matrix);

        int curr_max = Math.max(down, up);
        curr_max = Math.max(curr_max, left);
        curr_max = Math.max(curr_max, right) + 1;

        memo[i][j] = curr_max;

        return memo[i][j];
    }
}
