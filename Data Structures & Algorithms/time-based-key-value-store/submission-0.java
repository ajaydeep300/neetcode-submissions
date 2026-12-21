class Pair{
    int time;
    String val;

    public Pair(int time, String val){
        this.time = time;
        this.val = val;
    }
}
class TimeMap {

    Map<String, List<Pair>> keyStore;
    public TimeMap() {
        keyStore = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        keyStore.computeIfAbsent(key, k -> new ArrayList<>()).add(new Pair(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        List<Pair> mostRecent = keyStore.getOrDefault(key, new ArrayList<>());
        int left = 0;
        int right = mostRecent.size() -1;
        String result = "";
        while(left <= right){
            int mid = left + (right - left)/2;
            if(mostRecent.get(mid).time <= timestamp){
                result = mostRecent.get(mid).val;
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }

        return result;
    }
}
