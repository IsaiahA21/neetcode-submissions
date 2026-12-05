/**
I thiunk its similar to coin change where we are told we have an array of coins and we are told to
use till we get to X for X, we we try each using recursion until we get to 0.

here we try with each word in dict unitl we get to empty string
*/

class Solution {
    List<String> wordDict;
    String s;
    Boolean[] memo;

    public boolean wordBreak(String s, List<String> wordDict) {
        this.wordDict = wordDict;
        this.s = s;
        memo = new Boolean[s.length()+1];
        return dfs(0);
    }

    private boolean dfs(int start) {
        if (memo[start] != null){
            return memo[start];
        }
        if (start == s.length()) {
            return true;
        }

        for (String wrd : wordDict) {
            // process word
            int wrd_end_idx = start + wrd.length();
            if (wrd_end_idx <= s.length() && s.startsWith(wrd,start)){
                if (dfs(wrd_end_idx)){
                    memo[start] = true;
                    return memo[start];
                }
            }
        }
        memo[start] = false;
        return memo[start];
    }
}
