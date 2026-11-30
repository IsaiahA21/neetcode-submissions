class Solution {
    int[] memo;
    public int climbStairs(int n) {
        memo = new int[n + 1]; // if n=3, [indices: 0,1,2,3]

        Arrays.fill(memo, -1);
        memo[0] = 1;
        memo[1] = 1;
        return ways(n);
    }

    private int ways(int n) {
        if (n < 0) {
            return 0;
        }
        if (memo[n] != -1) {
            return memo[n];
        }
        memo[n] = ways(n - 1) + ways(n - 2);
        return memo[n];
    }
}
