class Pair{
    int time;
    String value;

    public Pair(int time, String val){
        this.time = time;
        this.value = val;
    }
}

class TimeMap {
    Map<String, List<Pair>> keyStore;
    public TimeMap() {
        keyStore = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!keyStore.containsKey(key)){
            keyStore.put(key, new ArrayList<>());
        }

        keyStore.get(key).add(new Pair(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        if(!keyStore.containsKey(key)){
            return "";
        }
        List<Pair> list = keyStore.get(key);
        int left = 0;
        int right = list.size() - 1;

        String ret = "";

        while(left <= right){
            int mid = left + (right - left)/2;

            if(list.get(mid).time <= timestamp){
                ret = list.get(mid).value;
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }

        return ret;
    }
}
