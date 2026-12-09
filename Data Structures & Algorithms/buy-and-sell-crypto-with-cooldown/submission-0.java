/**
Our only choice is buy or sell on a day.
on the first day we can only buy
*/
class Solution {
    int[][] memo;
    int n;
    public int maxProfit(int[] prices) {
        this.n = prices.length;
        memo = new int[n][2]; // 0 is selling, 1 is buying

        for (int i = 0; i < n; i++) {
            Arrays.fill(memo[i], -1);
        }

        return dfs(0, 1, prices); // on the first day we can only buy
    }

    private int dfs(int i, int buying, int[] prices) {
        if (i >= n) {
            return 0;
        }

        if (memo[i][buying] != -1) {
            return memo[i][buying];
        }

        if (buying == 1) {
            int cooldown = dfs(i + 1, buying, prices);
            int buy = dfs(i + 1, 0, prices) - prices[i];
            memo[i][1] = Math.max(cooldown, buy);

            return memo[i][1];
        } else {
            int cooldown = dfs(i + 1, buying, prices);

            // after we sell we need to cooldown(so speak a day)
            int sell = dfs(i + 2, 1, prices) + prices[i];
            memo[i][0] = Math.max(cooldown, sell);
            return memo[i][0];
        }
    }
}
