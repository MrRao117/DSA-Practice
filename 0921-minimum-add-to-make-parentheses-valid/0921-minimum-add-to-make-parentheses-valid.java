class Solution {
    public int minAddToMakeValid(String s) {
        int open = 0; // number of open brackets in imaginary stack
        int addition = 0; // number of extra open bracktes needed to make string valid
        for(char ch: s.toCharArray()){
            if(ch=='('){
                open++;
            }
            else{
                if(open>0){
                    open--;
                }
                else{
                    addition++;
                }
            }
        }
        return open+addition;
        
        
        
        //takes O(n) space
        // Deque<Character> st = new ArrayDeque<>();
        // int addition = 0;
        // for(char ch: s.toCharArray()){
        //     // open bracket then insert
        //     if(ch=='('){
        //         st.push(ch);
        //         // addition++;
        //     }
        //     //close bracket
        //     else{
        //         if(st.isEmpty()){
        //             addition++;
        //         }
        //         else{
        //             st.pop();
        //         }
        //         // stack is empty
        //         // if(st.size()<1){
        //         //     st.push(ch);
        //         //     addition++;
        //         // }

        //         // //top is open bracket then pop
        //         // else if(st.peek()=='('){
        //         //     st.pop();
        //         //     addition--;
        //         // }

        //         // //top is either empty or closed bracket
        //         // else{
        //         //     st.push(ch);
        //         //     addition++;
        //         // }
                
        //     }
        // }

        // return addition+st.size();
    }
}