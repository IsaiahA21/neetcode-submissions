/***
Longest palindormic substing.
one char at a time?
- 'a' yes?
-
- 'b' yes?
*/
class Solution {
    int[] dp;
    int res_start_idx = 0;
    int res_len = 0;
    int n = -1;

    public String longestPalindrome(String s) {
        this.n = s.length();
        int[] dp = new int[n];

        for (int i = 0; i < n; i++) {
            // odd length
            expand(i, i, s); // solve subproblems

            // even length
            expand(i, i + 1, s); // solve subproblems
        }

        return s.substring(res_start_idx, res_start_idx + res_len);
    }

    /**
    two pointers
    Input: s = "ababd"

Output: "bab"
    */
    private void expand(int left, int right, String str) {
        if (left < 0 || right >= n) {
            return;
        }

        if (str.charAt(left) == str.charAt(right)) {
            int len = right - left + 1;
            if (len > res_len) {
                res_start_idx = left;
                res_len = len;
            }
            expand(--left, ++right, str);
        }
        
    }
}
