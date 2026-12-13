class Solution {
    Boolean[][] memo;
    int s_len;
    int p_len;
    String s;
    String p;

    public boolean isMatch(String s, String p) {
        this.p = p;
        this.s = s;
        s_len = s.length();
        p_len = p.length();
        memo = new Boolean[s_len+1][p_len+1];

        return dfs(0, 0);
    }

    private boolean dfs(int i, int j) {
        // Check if we already calculated this state
        if (memo[i][j] != null) {
            return memo[i][j];
        }
        // Pattern exhausted: success only if input is also exhausted
        if (j == p_len && i == s_len) {
            return true;
        }

        if (j == p_len) {
            return false;
        }

        // Check whether the current characters match
        boolean match = false;

        if (i < s_len) {
            if (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.') {
                match = true;
            }
        }

        // check whether the next pattern is "*"
        if (j + 1 < p_len && p.charAt(j + 1) == '*') {
            /* choices */
            // Choice 1: Skip the character and '*'
            boolean skip = dfs(i, j + 2);

            // Choice 2: Use '*' to match the current input Character
            boolean use_star = false;

            // if the current chars match, then move i and keep j.
            // keep j cause * is allowed to be used again
            if (match) {
                use_star = dfs(i + 1, j);
            }

            memo[i][j] = skip || use_star;
        }
        else {
            // No '*', then both character must match 
            if (match){
                memo[i][j] = dfs(i + 1, j+1);
            }else {
                memo[i][j] = false;
            }
        }

        return memo[i][j];
    }
}
