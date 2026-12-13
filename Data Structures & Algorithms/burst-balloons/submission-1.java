class Solution {
    Integer memo[][];
    int n;
    int[] nums;
    public int maxCoins(int[] nums) {
        n = nums.length;
        memo = new Integer[n + 2][n + 2];
        // boundary values
        int[] newNums = new int[n + 2];
        newNums[0] = newNums[n + 1] = 1;
        for (int i = 0; i < n; i++) {
            newNums[i + 1] = nums[i];
        }
        this.nums = newNums;

        return dfs(1, n);
    }

    private int dfs(int left, int right) {
        if (left > right) {
            return 0;
        }

        if (memo[left][right] != null) {
            return memo[left][right];
        }
        memo[left][right] = 0;
        for (int i = left; i < right + 1; i++) {
            int coins = nums[left - 1] * nums[i] * nums[right + 1];

            coins += dfs(left, i - 1) + dfs(i + 1, right);
            memo[left][right] = Math.max(memo[left][right], coins);
        }

        return memo[left][right];
    }
}
