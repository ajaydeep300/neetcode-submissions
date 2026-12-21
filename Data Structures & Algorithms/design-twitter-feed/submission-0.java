class Tweet{
    int tweetId;
    int time;

    public Tweet(int tweetId, int time){
        this.tweetId = tweetId;
        this.time = time;
    }
}

class Twitter {

    Map<Integer, Set<Integer>> followMap; // followerId, followingId
    Map<Integer, List<Tweet>> tweetMap; // userId, list of tweets 

    int timeStamp = 0;
    public Twitter() {
        followMap = new HashMap<>();
        tweetMap = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetMap.putIfAbsent(userId, new ArrayList<>());
        tweetMap.get(userId).add(new Tweet(tweetId, timeStamp));
        timeStamp++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        followMap.putIfAbsent(userId, new HashSet<>());
        followMap.get(userId).add(userId);

        PriorityQueue<Tweet> minHeap = new PriorityQueue<>((t1,t2) -> t1.time - t2.time);

        for(int following : followMap.get(userId)){
            List<Tweet> list = tweetMap.getOrDefault(following, new ArrayList<>());
            for(Tweet t : list){
                minHeap.offer(t);
                if(minHeap.size() > 10){
                    minHeap.poll();
                }
            }
        }

        List<Integer> result = new ArrayList<>();
        while(!minHeap.isEmpty()){
            result.add(minHeap.poll().tweetId);
        }
        Collections.reverse(result);
        return result;
    }
    
    public void follow(int followerId, int followeeId) {
        followMap.putIfAbsent(followerId, new HashSet<>());
        followMap.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(!followMap.get(followerId).isEmpty()){
            if(followMap.get(followerId).contains(followeeId)){
                followMap.get(followerId).remove(followeeId);
            }
        }
    }
}



