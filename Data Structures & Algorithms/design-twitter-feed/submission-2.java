class Twitter {
    HashMap<Integer, Set<Integer>> connections;
    HashMap<Integer, List<int[]>> posts;
    int timestamp;

    public Twitter() {
        connections = new HashMap<>();
        posts = new HashMap<>();
        timestamp = 0;
    }

    public void postTweet(int userId, int tweetId) {
        posts.putIfAbsent(userId, new ArrayList<>());

        // Store [tweetId, timestamp]
        posts.get(userId).add(new int[]{tweetId, timestamp++});
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> ans = new ArrayList<>();

        // Max heap ordered by timestamp
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b[0], a[0])
        );

        Set<Integer> users = new HashSet<>(
            connections.getOrDefault(userId, new HashSet<>())
        );

        // User should always see their own tweets
        users.add(userId);

        // Add the latest tweet of every relevant user
        for (int user : users) {
            List<int[]> userPosts = posts.get(user);

            if (userPosts != null && !userPosts.isEmpty()) {
                int index = userPosts.size() - 1;
                int[] tweet = userPosts.get(index);

                // [timestamp, userId, index]
                maxHeap.offer(new int[]{
                    tweet[1], user, index
                });
            }
        }

        // Extract at most 10 most recent tweets
        while (!maxHeap.isEmpty() && ans.size() < 10) {
            int[] current = maxHeap.poll();

            int timestamp = current[0];
            int user = current[1];
            int index = current[2];

            ans.add(posts.get(user).get(index)[0]);

            // Add the next older tweet from the same user
            if (index > 0) {
                int[] previousTweet = posts.get(user).get(index - 1);

                maxHeap.offer(new int[]{
                    previousTweet[1], user, index - 1
                });
            }
        }

        return ans;
    }

    public void follow(int followerId, int followeeId) {
        connections.putIfAbsent(followerId, new HashSet<>());
        connections.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (connections.containsKey(followerId)) {
            connections.get(followerId).remove(followeeId);
        }
    }
}