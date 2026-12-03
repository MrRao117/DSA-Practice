class Solution {
    public int minAddToMakeValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        int addition = 0;
        for(char ch: s.toCharArray()){
            // open bracket then insert
            if(ch=='('){
                st.push(ch);
                // addition++;
            }
            //close bracket
            else{
                if(st.isEmpty()){
                    addition++;
                }
                else{
                    st.pop();
                }
                // stack is empty
                // if(st.size()<1){
                //     st.push(ch);
                //     addition++;
                // }

                // //top is open bracket then pop
                // else if(st.peek()=='('){
                //     st.pop();
                //     addition--;
                // }

                // //top is either empty or closed bracket
                // else{
                //     st.push(ch);
                //     addition++;
                // }
                
            }
        }

        return addition+st.size();
    }
}