/*
Min Heap - use the minHeap to keep track of smallest intervals in bound of the query
*/
class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        // sort intervals
        int n = intervals.length;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // sort queries
        int q_len = queries.length;
        int[][] sorted_queries = new int[q_len][2]; //{queryVal, origIdx}
        for (int j = 0; j < q_len; j++) {
            sorted_queries[j][0] = queries[j];
            sorted_queries[j][1] = j;
        }
        Arrays.sort(sorted_queries, (a, b) -> Integer.compare(a[0], b[0]));

        // result array. 
        int[] res = new int[q_len];

        // minHeap of (interval length, interval_end)
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0])); // sort by interval length.
        
        int i =0;
        // for each query, see which intervals are in bound - meaning it a potential answer.
        for (int[] query : sorted_queries){
            int query_value =  query[0];
            int origIdx =  query[1];

            // add interval thats are in bound. the left val of the interval is <= to the query value
            while (i < n && intervals[i][0] <= query_value){
                int int_len = intervals[i][1] - intervals[i][0] +1;
                minHeap.add(new int[] {int_len, intervals[i][1]});
                i++;
            }

            // now remove intervals that ended before the query 
            while (!minHeap.isEmpty() && minHeap.peek()[1] < query_value){
                minHeap.poll();
            }

            // get the smallest interval that query exist in.
            res[origIdx] = (!minHeap.isEmpty()) ? minHeap.peek()[0] : -1;
        }
        return res;
    }
}
