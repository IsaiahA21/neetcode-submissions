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
sort(start)
use a maxHeap(end time) to keep track of how many meetings are currently happening
- add element to the heap-> active_room++ . max(res, active_room)

add meetings to heap and pop while time >= peek()
*/
class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if (intervals.isEmpty() || intervals.size() == 0){ return 0;}

        int n = intervals.size();
        int res = 0;
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(); // end times only
        Collections.sort(intervals, (a,b) -> Integer.compare(a.start, b.start));

        int time = 0;
        int active_rooms =0;
        for (Interval inter : intervals){
            time = inter.start;

            //first pop meetings that have finished
            while (!maxHeap.isEmpty() && maxHeap.peek() <= time){
                maxHeap.poll();
            }

            // queue up meeting
            maxHeap.offer(inter.end);
            res = Math.max(maxHeap.size(), res);// the min number of rooms needed is the max of the amount of meetings happening occcurently
        }

        return res;
    }
}
