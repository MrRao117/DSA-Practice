class RecentCounter {

    Deque<Integer> q;
    public RecentCounter() {
        q = new ArrayDeque<>();
    }
    
    public int ping(int t) {
        //1. record the request t in queue
        q.offer(t);
        
        //2. remove invalid request
        while(!q.isEmpty() && q.peek()<t-3000){
            q.poll();
        }
        
        //3. return valid request
        return q.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */