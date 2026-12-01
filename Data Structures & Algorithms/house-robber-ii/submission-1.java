class Solution {
    int[] memo;
    int[] nums;

    public int rob(int[] nums) {
        this.nums = nums;
        int n = nums.length;

        memo = new int[n];
        Arrays.fill(memo,-1);
        
        // we have two choices: rob first or run last
        int last = nums[n-1];
        this.nums[n-1] = 0; // rob first and skip the last
        int robFirst = best(n-1);

        memo = new int[n];
        Arrays.fill(memo,-1);


        nums[0] = 0; //skip first and rob the last
        this.nums[n-1] = last;
        int robLast = best(n-1);

        return Math.max(robFirst, robLast);
    }

    private int best(int n){
        if (n < 0){
            return 0;
        }
        if (memo[n] != -1){
            return memo[n];
        }

        // rob or skip. rob = nums[i] + dp[i-2](not robbing its niehgbor). skip = dp[i-1] 
        memo[n] = Math.max(nums[n] + best(n-2), best(n-1));

        return memo[n];
    }
}
