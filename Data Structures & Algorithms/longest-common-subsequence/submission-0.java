class Solution {
    Integer[][] memo;
    public int longestCommonSubsequence(String text1, String text2) {
        memo = new Integer[text1.length()][text2.length()];

        return lcs(0, 0, text1, text2);
    }

    private int lcs(int t1, int t2, String text1, String text2) {
        if (t1 >= text1.length()) {
            return 0;
        }
        if (t2 >= text2.length()) {
            return 0;
        }

        if (memo[t1][t2] != null) {
            return memo[t1][t2];
        }

        if (text1.charAt(t1) == text2.charAt(t2)) {
            memo[t1][t2] = lcs(t1 + 1, t2 + 1, text1, text2) + 1;
        } else {
            // try a different char
            memo[t1][t2] = Math.max(lcs(t1 + 1, t2, text1, text2), lcs(t1, t2 + 1, text1, text2));
        }

        return memo[t1][t2];
    }
}
