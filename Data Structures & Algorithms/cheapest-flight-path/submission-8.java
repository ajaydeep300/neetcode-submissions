class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer, List<int[]>> adj = new HashMap<>();
        //[source, [destination, price]]
        for(int[] flight : flights){
            adj.computeIfAbsent(flight[0],x -> new ArrayList<>()).add(new int[]{flight[1], flight[2]});
        }

        PriorityQueue<int[]> minheap = new PriorityQueue<>((a,b) -> a[0] - b[0]);
        minheap.add(new int[] {0, src, 0});

        while(!minheap.isEmpty()){
            int[] curLocation = minheap.poll();
            int cost = curLocation[0];
            int city = curLocation[1];
            int flight = curLocation[2];
            if(city == dst){
                return cost;
            }
            if(flight > k){
                continue;
            }

            for(int[] neighbor : adj.getOrDefault(city, Collections.emptyList())){
                int nextdst = neighbor[0];
                int nextPrice = neighbor[1];
                minheap.offer(new int[]{cost + nextPrice, nextdst, flight + 1});
            }
        }

        return -1;

    }
}
