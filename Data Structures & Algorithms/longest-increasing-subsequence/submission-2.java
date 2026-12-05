class Solution {
    int[] memo;
    int[] nums;
    public int lengthOfLIS(int[] nums) {
        this.nums = nums;
        int n = nums.length;
        memo = new int[n]; // intailly all 0
        
        int res = -1;

        for (int i = 0; i < n; i++) {
            int ans = dfs(i);
            res = Math.max(res, ans);
        }

        return res;
    }

    private int dfs(int i) {
        if (memo[i] != 0) {
            return memo[i];
        }
        int best = 1;
        for (int j = i - 1; j >= 0; j--) {
            if (nums[j] < nums[i]) {
                best = Math.max(best, 1 + dfs(j));
            }
        }
        memo[i] = best;

        return best;
    }
}
