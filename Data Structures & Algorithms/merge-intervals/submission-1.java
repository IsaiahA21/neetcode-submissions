/**
Im assuming already sorted
similar to insert intervals. difference now is the overlap all exisit in the intervals.
at at index i =1.
check overlap: overlap when curr start <= prev end
* then we merge but we dont add to result yet because the next interval could overall aswell.
* we need to keep track of the prev end, espcially after we have merged. cause the next one could

no overlap: curr_start > prev end.
add prev start and end to result because since we are stored we know nothing else overlaps.


*/
class Solution {
    public int[][] merge(int[][] intervals) {
        // sort
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0],b[0])); // compare each interval's start time
        List<int[]> res = new ArrayList<>();
        int n = intervals.length;

        int start = intervals[0][0]; // first interval start
        int end = intervals[0][1]; // first interval end

        for (int i = 1; i < n; i++) {
            int curr_start = intervals[i][0];
            int curr_end = intervals[i][1];

            if (curr_start <= end) { // overlap exist with prev. merge them
                start = Math.min(start, curr_start);
                end = Math.max(end, curr_end);

            }
            // else. add prev to result. it wouldnt overlap with anything else
            else {
                res.add(new int[] {start, end});

                // updated current to become prev
                start = curr_start;
                end = curr_end;
            }
        }

        // add the prev or the merge to the list.
        res.add(new int[] {start, end});

        return res.toArray(new int[0][]);
    }
}
