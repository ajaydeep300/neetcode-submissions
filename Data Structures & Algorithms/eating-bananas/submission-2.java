class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int left = 1;
        int right = piles[piles.length - 1];
        int k = right;
        while(left <= right){
            int mid = left + (right - left) / 2;
            int time = 0;
            for(int num : piles){
                if(num % mid != 0){
                    time += (num / mid) + 1;
                }
                else{
                    time += (num/ mid);
                }
            }
            if(time <= h){
                k = mid;
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }

        return k;
    }
}
