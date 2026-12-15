class MyQueue {
    Deque<Integer> st1;
    Deque<Integer> st2;
    public MyQueue() {
        st1 = new ArrayDeque<>();
        st2 = new ArrayDeque<>();
    }
    
    public void push(int x) {
        //1. shift all elements to stack 2 from stack 1
        while(!st1.isEmpty()){
            st2.push(st1.pop());
        }

        //2. insert into stack 1
        st1.push(x);

        //3. shift all elements from stack 2 to stack 1
        while(!st2.isEmpty()){
            st1.push(st2.pop());
        }
    }
    
    public int pop() {
        return st1.pop();
    }
    
    public int peek() {
        return st1.peek();
    }
    
    public boolean empty() {
        return st1.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */