/**
similar to insert intervals. difference now is the overlap all exisit in the intervals.
at at index i =0.
we add it to the result
we iterate, check if the current interval starts  before the interval we just added. if yes, we
merge by updating the one in the result list(it will be at the back) if they dont overlapp, we add
the current to the result. and update the prevEnd variable.

*/
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0])); // compare intervals start
        
        List<int[]> res = new ArrayList<>();
        int n = intervals.length;

        
        int prev_start = intervals[0][0]; // first interval start
        int prev_end = intervals[0][1]; // first interval end
res.add(new int[] {prev_start, prev_end});

        for (int i = 1; i < n; i++) {
            prev_end = res.getLast()[1];

            int curr_start = intervals[i][0];
            int curr_end = intervals[i][1];

            if (curr_start <= prev_end) { // overlap exist with prev
                // update the previous
                res.getLast()[1] = Math.max(prev_end, curr_end);

            }
            // else it doesnt overlap the previous therefore the current get add to the result
            else {
                res.add(new int[] {curr_start, curr_end});
            }
        }

        return res.toArray(new int[0][]);
    }
}
