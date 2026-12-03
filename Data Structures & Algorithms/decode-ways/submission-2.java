/**
at each char we have 2 choices: s[i] and s[i] + s[i+1]
* at s[i] possible if s[i] is not "0"
* at s[i] + s[i+1] possible if s[i] + s[i+1] is btwn 10 & 26.add()

we run dfs and we do each choice. kinda more like backtrack and if we get a solution and the
end(empty str), return 1 else 0
*/
class Solution {
    String s;
    int n;
    int[] memo; // index and ways. how many ways exist from that index onwards
    public int numDecodings(String s) {
        this.n = s.length();
        this.s = s;
        memo = new int[n+1];
        Arrays.fill(memo, -1);

        return dfs(0);
    }

    private int dfs(int i) {
        if (memo[i] != -1) {
            return memo[i];
        }
        // base case: i is now out of bounds
        if (i == n) {
            return 1;
        }

        int ways = 0;

        // take 1 str only
        if (s.charAt(i) != '0') {
            ways += dfs(i + 1);
        }

        // take 2 strs
        if ((i + 1) < n) {
            int ch = (s.charAt(i) - '0') * 10 + (s.charAt(i + 1) - '0');
            if (10 <= ch && ch <= 26) {
                ways += dfs(i + 2);
            }
        }
        memo[i] = ways;
        return ways;
    }
}
