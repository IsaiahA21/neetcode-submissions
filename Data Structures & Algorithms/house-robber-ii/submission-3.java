/** skipping the first or skip the last

*/
class Solution {
    int[] memo;
    int[] nums;

    public int rob(int[] nums) {
        if (nums.length == 1) return nums[0];
        this.nums = nums;
        int n = nums.length;

        memo = new int[n];
        Arrays.fill(memo,-1);
        
        // we have two choices: rob first or run last

        // rob first and skip the last
        int robFirst = best(n-2, 0);// stop on the second last element.  start from the first.

        memo = new int[n];
        Arrays.fill(memo,-1);
        //skip first and rob the last
        int robLast = best(n-1, 1);

        return Math.max(robFirst, robLast);
    }

    private int best(int n, int index){
        if (n < index){
            return 0;
        }
        if (memo[n] != -1){
            return memo[n];
        }

        // rob or skip. rob = nums[i] + dp[i-2](not robbing its niehgbor). skip = dp[i-1] 
        memo[n] = Math.max(nums[n] + best(n-2, index), best(n-1, index));

        return memo[n];
    }
}
