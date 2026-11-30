/**
Its like the house robber question - greedy
*/
class Solution {
    int[] memo;
    int[] cost;

    public int minCostClimbingStairs(int[] cost) {
        this.cost = cost;
        int n = cost.length;
        memo = new int[n];
        Arrays.fill(memo, -1);

        return Math.min(ways(n-1), ways(n-2)); // we can ge to the end from n-1(1 step) or n-2(2 steps)
    }

    private int ways(int n){
        if (n ==0){
            return cost[0];
        }
        if (n == 1)
        {
            return cost[1];
        }

        if (memo[n] != -1) return memo[n];

        memo[n] = Math.min(ways(n - 1), ways(n - 2)) + cost[n];

        return memo[n];
    }
}
