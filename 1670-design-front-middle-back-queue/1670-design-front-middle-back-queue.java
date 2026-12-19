class FrontMiddleBackQueue {
    Deque<Integer> q;
    public FrontMiddleBackQueue() {
        q = new ArrayDeque<>();
    }
    
    public void pushFront(int val) {
        q.offerFirst(val);
    }
    
    public void pushMiddle(int val) {
        List<Integer> list = new ArrayList();
        int n = q.size();
        for(int i = 0; i<n/2; i++){
            list.add(q.pollFirst());
        }

        q.offerFirst(val);

        for(int i = list.size() - 1; i >= 0; i--) {
            q.offerFirst(list.get(i));
        }
    }
    
    public void pushBack(int val) {
        q.offerLast(val);
    }
    
    public int popFront() {
        if(q.isEmpty()) return -1;
        return q.pollFirst();
    }
    
    public int popMiddle() {
        if(q.isEmpty()) return -1;
        List<Integer> list = new ArrayList();
        int n = q.size();
        for(int i = 0; i<(n-1)/2; i++){
            list.add(q.pollFirst());
        }

        int ans = q.pollFirst();

        for(int i = list.size()-1; i>=0; i--) {
            q.offerFirst(list.get(i));
        }
        return ans;
    }
    
    public int popBack() {
        if(q.isEmpty()) return -1;
        return q.pollLast();
    }
}

/**
 * Your FrontMiddleBackQueue object will be instantiated and called as such:
 * FrontMiddleBackQueue obj = new FrontMiddleBackQueue();
 * obj.pushFront(val);
 * obj.pushMiddle(val);
 * obj.pushBack(val);
 * int param_4 = obj.popFront();
 * int param_5 = obj.popMiddle();
 * int param_6 = obj.popBack();
 */