/** Greedy
sort by start.
keep the first interval end in a variable: prevEnd
iterate over the rest:
- when we see an overlap (curr_start < prev_end) {we "remove" the longest end and keep the shortest
 res++;
 prev_end = min (prev_end, curr_end)
 To explain why we take the min of prevEnd - is it so we avoid overlap. We are basically deleting the longer one  and ignoring that interval.
 Because the intervals are already sorted by start time, keeping the smaller end value shrinks the boundary we compare against next, minimizing future overlaps without needing to actually delete elements from the list
 }
 if no overlap
 then make prev_end = curr_end


**/
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int n = intervals.length;
        int res =0;
        int prev_end = intervals[0][1];

        for (int i =1; i < n; i++){
            
            // check if no overlap -> if curr_start is >= prev_end
            if (intervals[i][0] >= prev_end){
                prev_end = intervals[i][1]; // this becomes the prev interval. so check if anything overalaps it.
            }
            // overlap - curr_start < prev_end
            else {
                res++; // we need to remove overlap

                // to min the interval to remove, we "remove" the longer end time to miniize the chance of further overlaps.
                prev_end = Math.min(prev_end,intervals[i][1]); // to 
            }
        }

        return res;
    }
}
