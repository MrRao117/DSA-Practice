class Solution {
    public int longestValidParentheses(String s) {
        //initialize the stack with -1
        // if(s.length()==0 || s.length()==1){
        //     return 0;
        // }
        Deque<Integer> st = new ArrayDeque<>();
        st.push(-1);
        int maxLength = 0;
        for(int i = 0; i<s.length(); i++){
            //if open bracket then push its index
            int currLength = 0;
            if(s.charAt(i)=='('){
                st.push(i);
            }
            else{
                st.pop();
                //invalid case
                if(st.isEmpty()){
                    st.push(i);
                }
                //valid case
                else{
                    currLength = i-st.peek();
                    maxLength = Math.max(currLength, maxLength);
                }
            }
        }
        return maxLength;
    }
}