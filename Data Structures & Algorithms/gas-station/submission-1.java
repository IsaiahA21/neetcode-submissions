/**
brute force:

*/
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int sum_gas = 0, cost_sum = 0;

        for (int g : gas) {
            sum_gas += g;
        }

        for (int c : cost) {
            cost_sum += c;
        }

        if (cost_sum > sum_gas) {
            return -1;
        }

        int tank = 0;
        int res =0;
        // greedy, if the the tank is 0, we move to the next index becuase we know that cause net
        // gas > 0 then we have a solution somewhere. if the last index is where res is moved too
        // then we know that for sure its going to be mathically bigger than the eveything to the
        // left

        for (int i = 0; i < n; i++) {
            tank += gas[i] - cost[i];

            if (tank < 0) {
                tank = 0; // reset
                res = i + 1;
            }
        }
        return res;
    }
}
