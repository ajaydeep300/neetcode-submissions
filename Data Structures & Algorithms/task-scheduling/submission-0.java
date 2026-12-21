class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> freqMap = new HashMap<>();
        for(char c : tasks){
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> b - a);
        
        maxHeap.addAll(freqMap.values());
        Queue<int[]> cooldown = new LinkedList<>(); // freqLeft, availableTime

        int time = 0;
        while(!maxHeap.isEmpty() || !cooldown.isEmpty()){
            time++;
            if(!maxHeap.isEmpty()){
                int freq = maxHeap.poll() - 1;
                if(freq > 0){
                    cooldown.offer(new int[] {freq, time + n});
                }
            }

            if(!cooldown.isEmpty() && cooldown.peek()[1] == time){
                maxHeap.offer(cooldown.poll()[0]);
            }
        }


        return time;
        
    }
}
