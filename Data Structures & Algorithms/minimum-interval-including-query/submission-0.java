/**
brute force.
for each query iterate over intervals. if query[j] is inclusive in the interval(s),
 and gradb the smallest size.
 else return -1;
*/
class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int q_size = queries.length;
        int n = intervals.length;

        int[] res = new int[q_size];
        Arrays.fill(res, -1);

        for (int j = 0; j < q_size; j++) {
            int query = queries[j];
            int ans = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (intervals[i][0] <= query && intervals[i][1] >= query) {
                    ans = Math.min(ans, intervals[i][1] - intervals[i][0] + 1);
                    res[j] = ans;
                }
            }
            
        }

        return res;
    }
}
