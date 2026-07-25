class Twitter {
    private final Map<Integer, Set<Integer>> users;
    private final Map<Integer, List<int[]>> tweetMap;
    private int count;
    public Twitter() {
        this.count = 0;
        this.users = new HashMap<>();
        this.tweetMap = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        tweetMap.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[] {count++, tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> result = new ArrayList<>();
        PriorityQueue<int[]> maxHeap =
            new PriorityQueue<>(Comparator.comparingInt((int[] a) -> a[0]).reversed());

        this.users.computeIfAbsent(userId, k -> new HashSet<>()).add(userId);

        for (int followeeId : this.users.get(userId)) {
            if (tweetMap.containsKey(followeeId)) {
                List<int[]> tweets = tweetMap.get(followeeId);
                int index = tweets.size() - 1;
                int[] tweet = tweets.get(index);
                maxHeap.offer(new int[] {tweet[0], tweet[1], followeeId, index});
            }
        }

        while (!maxHeap.isEmpty() && result.size() < 10) {
            int[] curTweet = maxHeap.poll();
            result.add(curTweet[1]);

            if (curTweet[3] > 0) {
                int nextIndex = curTweet[3] - 1;
                int[] tweet = tweetMap.get(curTweet[2]).get(nextIndex);
                maxHeap.offer(new int[] {tweet[0], tweet[1], curTweet[2], nextIndex});
            }
        }
        return result;
    }

    public void follow(int followerId, int followeeId) {
        this.users.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
        this.users.get(followerId).add(followerId); // optional, or do this in getNewsFeed
    }

    public void unfollow(int followerId, int followeeId) {
        if (followerId == followeeId)
            return; // do not unfollow self
        Set<Integer> followees = this.users.get(followerId);
        if (followees != null) {
            followees.remove(followeeId);
        }
    }
}
