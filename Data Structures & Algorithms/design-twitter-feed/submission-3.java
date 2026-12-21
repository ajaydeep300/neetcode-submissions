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
    int timeStamp;

    public Twitter() {
        timeStamp = 0;
        tweetMap = new HashMap<>();
        followMap = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetMap.putIfAbsent(userId, new ArrayList<>());
        tweetMap.get(userId).add(new Tweet(tweetId, timeStamp++));
    }
    
    public List<Integer> getNewsFeed(int userId) {
        followMap.putIfAbsent(userId, new HashSet<>());
        followMap.get(userId).add(userId);
        PriorityQueue<Tweet> minheap = new PriorityQueue<>((a,b) -> (a.time - b.time));
        
        for(int following : followMap.get(userId)){
            List<Tweet> list = tweetMap.getOrDefault(following, new ArrayList<>());
            for(Tweet t : list){
                minheap.offer(t);
                if(minheap.size() > 10){
                    minheap.poll();
                }
            }
        } 

        List<Integer> result = new ArrayList<>();
        while(!minheap.isEmpty()){
            result.add(minheap.poll().tweetId);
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
