class Tweet{
    int tweetId;
    int time;

    public Tweet(int tweetId, int time){
        this.tweetId = tweetId;
        this.time = time;
    }

}
class Twitter {
    Map<Integer, List<Tweet>> tweetMap;
    Map<Integer, Set<Integer>> followMap;
    int timestamp;

    public Twitter() {
        this.tweetMap = new HashMap<>();
        this.followMap = new HashMap<>();
        this.timestamp = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetMap.put(userId, tweetMap.getOrDefault(userId, new ArrayList<>()));
        tweetMap.get(userId).add(new Tweet(tweetId, timestamp));
        timestamp++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> minheap = new PriorityQueue<>((a,b) -> (a.time - b.time));
        followMap.putIfAbsent(userId, new HashSet<>());
        Set<Integer> followlist = followMap.get(userId);
        followlist.add(userId);

        for(int user : followlist){
            if(tweetMap.containsKey(user)){
                for(Tweet t : tweetMap.get(user)){
                    minheap.offer(t);

                    if(minheap.size() > 10){
                        minheap.poll();
                    }
                }
            }
        }
        List<Integer> ret = new ArrayList<>();
        while(!minheap.isEmpty()){
            ret.add(0,minheap.poll().tweetId);
        }

        return ret;
    }
    
    public void follow(int followerId, int followeeId) {
        if(!followMap.containsKey(followerId)){
            followMap.put(followerId, new HashSet<>());
        }

        followMap.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {

        if(followMap.get(followerId).contains(followeeId)){
            followMap.get(followerId).remove(followeeId);
        }
    }
}
