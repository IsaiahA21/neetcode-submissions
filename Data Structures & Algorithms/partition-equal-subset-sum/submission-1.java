class Solution {
    int[] nums;
    int n;

    // 2d cache cause the subproblem depends on two changing varaibles: index & remainer
    Boolean[][] memo; // n * target +1

    public boolean canPartition(int[] nums) {
        n = nums.length;
        this.nums = nums;
        
        int total =0;
        for (int num : nums) {
            total += num;
        }

        // Equal partition of odd total is mathematically impossible.
        if (total %2 != 0){
            return false;
        }
        int target = total /= 2;
        

        memo = new Boolean[n][target +1];//

        return dfs(0, target);
    }

    private boolean dfs(int i, int target) {

        if (target == 0) {
            return true;
        }

        if (n == i || target < 0){
            return false; // gone too far
        }

         // Have we already solved this subproblem?
        if (memo[i][target] != null){
            return memo[i][target];
        }
        // at each point: take nums[i] or skip nums[i]      
        memo[i][target] = (dfs(i+1, target - nums[i]) ||   dfs(i+1, target));
        return memo[i][target];

    }
}
