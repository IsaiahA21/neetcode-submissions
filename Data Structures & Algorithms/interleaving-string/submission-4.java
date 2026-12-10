class Solution {
    int s3_len;
    int s1_len;
    int s2_len;
    String s1;
    String s2;
    String s3;
    Boolean[][] memo;
    public boolean isInterleave(String s1, String s2, String s3) {
        this.s3 = s3;
        this.s1 = s1;
        this.s2 = s2;
        s3_len = s3.length();
        s1_len = s1.length();
        s2_len = s2.length();
        if (s1_len + s2_len > s3_len){
            return false;
        }
        memo = new Boolean[s1_len+1][s2_len+1];
        return dfs(0, 0); // i is s1. j is s2
    }

    private boolean dfs(int i, int j) {
        if (i + j == s3_len) {
            return true;
        }
        if (memo[i][j] != null){
            return memo[i][j];
        }
        // System.out.println("char at s3:" + s3.charAt(i+j) + ". char at s2:" + s2.charAt(j) + ".
        // char at s1:" + s1.charAt(i)); choose s1
        if (i < s1_len && s3.charAt(i + j) == s1.charAt(i) && dfs(i + 1, j)) {
            memo[i][j] = true;
            return memo[i][j];
        }



        // choose s2
        if (j < s2_len && s3.charAt(i + j) == s2.charAt(j) && dfs(i, j + 1)) {
            memo[i][j] = true;
            return memo[i][j];
        }
        memo[i][j] = false;
        return memo[i][j];
    }
}
