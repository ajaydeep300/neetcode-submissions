class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<int[]>> adj = new HashMap<>();
        for(int[] time : times){
        adj.computeIfAbsent(time[0], x -> new ArrayList<>()).add(new int[]{ time[1], time[2] });
            // [[start veritce, [{end veritce, time taken}]]
        }

        PriorityQueue<int[]> minheap = new PriorityQueue<>((a,b) -> a[0] - b[0]);
        // [{time taken till now, end vertice}]

        minheap.offer(new int[] {0, k});

        Set<Integer> visit = new HashSet<>();
        int time = 0;

        while(!minheap.isEmpty()){
            int[] cur = minheap.poll();
            int t = cur[0];
            int start = cur[1];
            if(visit.contains(start)){
                continue;
            }
            visit.add(start);
            time = t;

            if(adj.containsKey(start)){
                for(int[] neighbor : adj.get(start)){
                    int end = neighbor[0];
                    int timeDistance = neighbor[1];
                    if(!visit.contains(end)){
                        minheap.offer(new int[] {t + timeDistance, end});
                    }
                }
            }
        }

        return visit.size() == n ? time : -1;
    }
}
