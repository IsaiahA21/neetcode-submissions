/**
solution usingn loop not recursion
*/
class Solution {
    int res_start_idx = 0;
    int res_len = 0;
    int n;

    public String longestPalindrome(String s) {
        this.n = s.length();

        for (int i = 0; i < n; i++) {
            // odd length
            expand(i, i, s); // solve subproblems

            // even length
            expand(i, i + 1, s); // solve subproblems
        }

        return s.substring(res_start_idx, res_start_idx + res_len);
    }

    public void expand(int left, int right, String str) {
        while (left >= 0 && right < n && str.charAt(left) == str.charAt(right)) {
            int len = right - left + 1;
            if (len > res_len) {
                res_start_idx = left;
                res_len = len;
            }
            left--;
            right++;
        }
    }
}
