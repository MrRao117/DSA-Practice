class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> st = new ArrayDeque<>();

        for(char ch: s.toCharArray()){
            if(!st.isEmpty()){
                if(st.peek()!=ch){
                    st.push(ch);
                }
                else{
                    st.pop();
                }
            }
            else{
                st.push(ch);
            }
        }
        if(st.isEmpty()){
            return "";
        }else{
            StringBuilder sb = new StringBuilder();
            while(!st.isEmpty()){
                sb.append(st.peek());
                st.pop();
            }
            return sb.reverse().toString();
        }
        
    }
}