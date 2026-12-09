/**
Return the number of different ways that you can build the expression such that the total sum equals
target.
- different ways mean combination

dp

*/

public record Key(Integer index, Integer val) {}

class Solution {
    HashMap<Key, Integer> memo; // {(i,val): ways to reach}
    int n;
    public int findTargetSumWays(int[] nums, int target) {
        memo = new HashMap<>();
        this.n = nums.length;
        return dfs(0, target, nums); // goal is to get target to 0
    }
    private int dfs(int i, int remain, int[] nums) {
        if (i == n && remain == 0) {
            return 1;
        }
        if (i >= n) {
            return 0;
        }

        if (memo.containsKey(new Key(i, remain))) {
            return memo.get(new Key(i, remain));
        }


        // add. target = 0 + nums[i]
        int add = dfs(i + 1, -nums[i] + remain , nums);

        // subtract.  target = 0 - nums[i]
        int sub = dfs(i + 1, nums[i] + remain, nums);

        memo.put(new Key(i, remain), sub + add);
        return sub + add;
    }
}
