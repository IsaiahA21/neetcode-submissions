class Solution {
    Integer[][] memo;
    public int numDistinct(String s, String t) {
        memo = new Integer[s.length()][t.length()];

        return dfs(0, 0, s, t);
    }

    private int dfs(int i, int j, String s, String t) {
        if (i == s.length() & j != t.length()) {
            return 0;
        }

        if (j == t.length()) {
            return 1;
        }
        if (memo[i][j] != null) {
            return memo[i][j];
        }

        int path = 0;
        if (s.charAt(i) == t.charAt(j)) {
            path += dfs(i + 1, j + 1, s, t);
        }
        path += dfs(i + 1, j, s, t);
        memo[i][j] = path;

        return path;
    }
}
