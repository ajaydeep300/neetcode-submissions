class MedianFinder {
    List<Integer> list;

    public MedianFinder() {
        list = new ArrayList<>();
    }
    
    public void addNum(int num) {
        list.add(num);
    }
    
    public double findMedian() {
        Collections.sort(list);
        int n = list.size();
        double ans = 0.0;
        if(n%2 == 1){
            return list.get(n/2);
        }else{

            ans = ((list.get(n/2) + list.get((n-1)/2)) / 2.0);
        }
        return ans;
    }
}
