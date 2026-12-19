/**
When we insert we can insrt  at 3 places: start, middle, end

from there check if overlap
*/
class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        List<int[]> res = new ArrayList<>();
        int start = newInterval[0];
        int end = newInterval[1];

        for (int i = 0; i < n; i++) {
            // the new interval comes before the current interval
            if (end < intervals[i][0]) {
                res.add(new int[] {start, end});
                // add the rest of intervals
                while(i < n){
                    res.add(intervals[i]);
                    i++;
                }
                 return res.toArray(new int[res.size()][]);
            } else if (intervals[i][1] < start) {
                // the current interval comes before the new interval
                res.add(intervals[i]);
            } else {
                // the new interval overlaps with the current interval
                // intervals[i][1]>= starts  end >= intervals[i][0]
                // it starts before the current ends or it ends after the current starts
                start = Math.min(start, intervals[i][0]);
                end = Math.max(end, intervals[i][1]);
            }
        }

        // else the new interval comes afterwards
        res.add(new int[]{start, end});

        return res.toArray(new int[res.size()][]);
    }
}
