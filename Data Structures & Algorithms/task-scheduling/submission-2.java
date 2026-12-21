class Solution {
    public int leastInterval(char[] tasks, int n) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(char c : tasks){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> (b-a));
        Queue<int[]> waiting = new LinkedList<>();

        maxHeap.addAll(map.values());
        int time = 0;

        while(!maxHeap.isEmpty() || !waiting.isEmpty()){
            time++;

            if(!maxHeap.isEmpty()){
                int taskfreq = maxHeap.poll() - 1;
                if(taskfreq != 0){
                    waiting.offer(new int[] {taskfreq, time + n});
                }
            }

            if(!waiting.isEmpty()){
                if(waiting.peek()[1] == time){
                    maxHeap.offer(waiting.poll()[0]);
                }
            }
        }

        return time;
    }
}
