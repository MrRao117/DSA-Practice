class BrowserHistory {
    Deque<String> currHistory;
    Deque<String> forwardHistory;
    public BrowserHistory(String homepage) {
        currHistory = new ArrayDeque<>();
        forwardHistory = new ArrayDeque<>();
        // insert home page
        currHistory.push(homepage);
    }
    
    public void visit(String url) {
        currHistory.push(url);
        // clear forward History
        forwardHistory.clear();
    }
    
    public String back(int steps) {
        // move back and insert in forward history;
        int k = 0;
        while(k<steps && currHistory.size()>1){
            forwardHistory.push(currHistory.pop());
            k++;
        }
        return currHistory.peek();
    }
    
    public String forward(int steps) {
        int k = 0;
        while(k<steps && forwardHistory.size()>0){
            currHistory.push(forwardHistory.pop());
            k++;
        }
        return currHistory.peek();
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */