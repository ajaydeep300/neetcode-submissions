class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int K) {
        // 1) Build adjacency list
        Map<Integer,List<int[]>> adj = new HashMap<>();
        for(int[] f: flights){
            adj.computeIfAbsent(f[0], x -> new ArrayList<>())
               .add(new int[]{f[1], f[2]});
        }

        // 2) Min-heap of (costSoFar, city, flightsTaken)
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, src, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int cost    = cur[0];
            int city    = cur[1];
            int flight = cur[2];

            // If we’ve reached destination, it must be the cheapest so far
            if (city == dst) return cost;

            // If we’ve used up our K-stop budget, can’t go further
            if (flight > K) continue;

            // Explore neighbours
            for (int[] nei : adj.getOrDefault(city, Collections.emptyList())) {
                int nextCity = nei[0];
                int price    = nei[1];
                pq.offer(new int[]{ cost + price, nextCity, flight + 1 });
            }
        }

        return -1;
    }
}
