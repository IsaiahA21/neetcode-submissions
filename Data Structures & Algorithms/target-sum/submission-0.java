/**
Return the number of different ways that you can build the expression such that the total sum equals
target.
- different ways mean combination

dp

*/

public record Key(Integer index, Integer val) {}

class Solution {
    HashMap<Key, Integer> memo; // {(i,val): number}
    int n;
    public int findTargetSumWays(int[] nums, int target) {
        memo = new HashMap<>();
        this.n = nums.length;
        return dfs(0, target, nums);
    }
    private int dfs(int i, int target, int[] nums) {
        if (i == n && target == 0) {
            return 1;
        }
        if (i >= n) {
            return 0;
        }

        if (memo.containsKey(new Key(i, target))) {
            return memo.get(new Key(i, target));
        }


        // add
        int add = dfs(i + 1, target + nums[i], nums);

        // subtract
        int sub = dfs(i + 1, target - nums[i], nums);

        memo.put(new Key(i, target), sub + add);
        return sub + add;
    }
}
