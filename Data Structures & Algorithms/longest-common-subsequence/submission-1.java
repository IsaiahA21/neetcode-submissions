/**
Great solution, as always, but even if you solve this starting at the first cell of the table, it
would still be a bottom-up approach. Tabulation is called bottom-up because we are starting from a
smaller problem and we are building up to the larger problem's solution. Memoization is called a
top-down approach because we start from the larger problem and break into smaller problems using
recursion (something like recursiveFunction(n - 1)).

So, basically, tabulation DP, which is what is done here, is bottom-up.
Memoization DP is top-down.
*/
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length(); // row
        int m = text2.length(); // col
        int[][] dp = new int[n + 1][m + 1];

        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                if (text1.charAt(i) == text2.charAt(j)) {
                    dp[i][j] = 1 + dp[i + 1][j + 1];
                } else {
                    int down = dp[i + 1][j];
                    int right = dp[i][j + 1];
                    dp[i][j] = Math.max(down, right);
                }
            }
        }

        return dp[0][0];
    }
}
