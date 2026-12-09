class Solution {
    Integer[][] memo;
    int c;
    public int change(int amount, int[] coins) {
        c = coins.length;
        memo = new Integer[c][amount + 1]; // row is coins, col is amount

        return combination(0, amount, coins);
    }

    /**
    take the current coin or skip. we want combination not permutation
    */
    private int combination(int i, int remaining, int[] coins) {
        // out of bound
        if (i >= c || remaining < 0) {
            return 0;
        }

        if (memo[i][remaining] != null) {
            return memo[i][remaining];
        }

        if (remaining == 0) {
            memo[i][remaining] = 1;
            return memo[i][remaining];
        }
        int take = combination(i, remaining - coins[i], coins);
        int skip = combination(i + 1, remaining, coins);
        memo[i][remaining] = take + skip;
        return memo[i][remaining];
    }
}
