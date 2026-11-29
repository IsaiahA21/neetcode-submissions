/**
Disktraja algorithm with w/ a twist (we have to count the number of node we tree)

build egdes
PriorityQueue and BFS(level travseral)
*/
class Solution {
    int res = -1;
    Map<Integer, List<int[]>> adj; // {src -> [price, dst]}
    boolean[] visited;

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        adj = new HashMap<>();
        PriorityQueue<int[]> queue = new PriorityQueue<>(
            Comparator.comparingInt(a -> a[0])); //[totalPrice, airport, flightsTaken]
        visited = new boolean[n];
        int maxFlights = k + 1;

        // build adj
        for (int i = 0; i < n; i++) {
            adj.put(i, new ArrayList<>());
        }

        // directed edge
        for (int[] flight : flights) {
            int s = flight[0];
            int d = flight[1];
            int cost = flight[2];
            adj.get(s).add(new int[] {cost, d});
        }

        // minCost[airport][flightTake]
        int[][] minCost = new int[n][maxFlights + 1];
        for (int[] row : minCost) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        /** run Dijkstra's algorithm */
        queue.add(new int[] {
            0,
            src,
            0,
        }); // the cost to start here is 0, and we have tajesns
        minCost[src][0] = 0;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();

            int price = curr[0];
            int airport = curr[1];
            int flightsTaken = curr[2];

            // Skip if a cheaper price for this
            // exact airport + flight count state has been found
            if (price > minCost[airport][flightsTaken]) {
                continue;
            }

            // Check if the current airport is the destination
            if (airport == dst) {
                return price;
            }

            // We've used all allowed flights, so we can't take
            // another flight from this airport
            if (flightsTaken == maxFlights) {
                continue;
            }

            for (int[] nei : adj.get(airport)) {
                int cost = nei[0];
                int nextAirport = nei[1];

                int newPrice = price + cost;
                int nextFlights = flightsTaken + 1;

                // Only update if this is a cheaper price for this
                // specific airport + flight count combination
                if (newPrice < minCost[nextAirport][nextFlights]) {
                    minCost[nextAirport][nextFlights] = newPrice;

                    queue.add(new int[] {newPrice, nextAirport, nextFlights});
                }
            }
        }

        return -1;
    }
}
