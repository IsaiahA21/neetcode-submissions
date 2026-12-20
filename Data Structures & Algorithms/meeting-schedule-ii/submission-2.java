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

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        int n = intervals.size();
        int res = 0, rooms = 0;
        int s_idx = 0, e_idx = 0;
        int[] starts = new int[n];
        int[] ends = new int[n];

        for (int i = 0; i < n; i++) {
            starts[i] = intervals.get(i).start;
            ends[i] = intervals.get(i).end;
        }

        Arrays.sort(starts);
        Arrays.sort(ends);

        while (s_idx < n) {
            // meeting begins before the current meeting ends. so we need another room
            if (starts[s_idx] < ends[e_idx]) {
                s_idx++;
                rooms++;
                res = Math.max(rooms, res);
            }

            // starts[s_idx] >= ends[end_idx]. a meeting ended before the meeting is starting
            else {
                rooms--;
                e_idx++;
            }
        }

        return res;
    }
}
