class Solution {
    public int longestValidParentheses(String s) {
        int open = 0, close = 0, ans1 = 0;
        //left to right
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch=='('){
                open++;
            }else{
                close++;
            }

            if(close>open){
                //invalid-> reset
                open = 0;
                close = 0;
            }
            else if(open==close){
                ans1 = Math.max(ans1, 2*close);
            }
        }

        open=0;
        close=0;
        int ans2 = 0;
        //right to left
        for(int i=s.length()-1; i>=0; i--){
            char ch = s.charAt(i);
            if(ch=='('){
                open++;
            }else{
                close++;
            }

            if(close<open){
                //invalid-> reset
                open = 0;
                close = 0;
            }
            else if(open==close){
                ans2 = Math.max(ans2, 2*open);
            }
        }
        return Math.max(ans1, ans2);
        
        
        
        
        
        
        // //initialize the stack with -1
        // // if(s.length()==0 || s.length()==1){
        // //     return 0;
        // // }
        // Deque<Integer> st = new ArrayDeque<>();
        // st.push(-1);
        // int maxLength = 0;
        // for(int i = 0; i<s.length(); i++){
        //     //if open bracket then push its index
        //     int currLength = 0;
        //     if(s.charAt(i)=='('){
        //         st.push(i);
        //     }
        //     else{
        //         st.pop();
        //         //invalid case
        //         if(st.isEmpty()){
        //             st.push(i);
        //         }
        //         //valid case
        //         else{
        //             currLength = i-st.peek();
        //             maxLength = Math.max(currLength, maxLength);
        //         }
        //     }
        // }
        // return maxLength;
    }
}