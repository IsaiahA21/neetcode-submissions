/**
using dp.

dp[i] -. is the max sum at eahc i
at each i the choice is:
* expand or end

at each we say what if we stop and what if we went.
we stop when adding it gives us a smaller than we have.
*/
class Solution {
    int n;
    int res;
    Integer[] memo;

    public int maxSubArray(int[] nums) {
        n = nums.length;
        memo = new Integer[n];
        memo[n - 1] = nums[n - 1]; // just itself
        res = memo[n - 1];
        
        for (int i = n - 2; i >= 0; i--) {
            memo[i] = Math.max(nums[i], nums[i] + memo[i + 1]);
            res = Math.max(res, memo[i]);
        }
        return res;
    }
}
