class Pair{
    int freq;
    int available;

    public Pair(int freq, int available){
        this.freq = freq;
        this.available = available;
    }
}
class Solution {
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<Integer> maxheap = new PriorityQueue<>((a,b) -> (b - a));
        Queue<Pair> timer = new LinkedList<>();
        Map<Character, Integer> freqmap = new HashMap<>();
        int time = 0;
        
        for(char task : tasks){
            freqmap.put(task, freqmap.getOrDefault(task, 0) + 1);
        }

        for(Map.Entry<Character, Integer> entry : freqmap.entrySet()){
            maxheap.offer(entry.getValue());
        }

        while(!maxheap.isEmpty() || !timer.isEmpty()){
            if(!maxheap.isEmpty()){
                int fre = maxheap.poll();
                fre -= 1;
                if(fre > 0){
                    timer.offer(new Pair(fre, time + n));
                }
            }

            if(!timer.isEmpty()){
                if(timer.peek().available == time){
                    maxheap.offer(timer.peek().freq);
                    timer.poll();
                }
            }
            time++;

        }

        return time;
    }
}
