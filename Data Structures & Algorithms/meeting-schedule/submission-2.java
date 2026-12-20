/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

/**
sort by start.

prev_end = interval[0]
if there is an overlap(curr_start < prev_end) return false
else{
i++
prev_end = curr_end
}
*/
class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        if (intervals.size() == 0) return true;

        Collections.sort(intervals, (a,b) -> Integer.compare(a.start, b.start));
        int n = intervals.size();
        int prev_start = intervals.getFirst().start;
        int prev_end = intervals.getFirst().end;

        for (int i = 1; i < n; i++) {
            // check for overlap - curr_start < prev_end
            if (intervals.get(i).start < prev_end) {
                return false;
            }
            prev_end = intervals.get(i).end; // when theres no overlap the curr interval end will be
                                             // further out than the prev
        }
        return true;
    }
}
