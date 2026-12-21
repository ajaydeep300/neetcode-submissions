class Tweet{

    private int userId;
    private int tweetId;
    private int time;
    public Tweet(int userId, int tweetId, int time){
        this.tweetId = tweetId;
        this.userId = userId;
        this.time = time;
    }
}

class Twitter {
    Map<Integer, Set<Integer>> followMap;
    Map<Integer, List<Tweet>> tweetMap;
    private int time;
    public Twitter() {
        followMap = new HashMap<>();
        tweetMap = new HashMap<>();
        this.time = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        tweetMap.putIfAbsent(userId, new ArrayList<>());
        tweetMap.get(userId).add( new Tweet(userId, tweetId, time));
        time++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> minHeap = new PriorityQueue<>((a,b) -> (a.time - b.time));
        List<Integer> result = new ArrayList<>();
        followMap.putIfAbsent(userId, new HashSet<>());
        Set<Integer> following = followMap.get(userId);
        following.add(userId);

        for(int user : following){
            if(tweetMap.containsKey(user)){
                for(Tweet t : tweetMap.get(user)){
                    minHeap.offer(t);

                    if(minHeap.size() > 10){
                        minHeap.poll();
                    }
                }
            }
        }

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
        followMap.putIfAbsent(followerId, new HashSet<>());
        if(followMap.get(followerId).contains(followeeId)){
            followMap.get(followerId).remove(followeeId);
        }
        
    }
}









