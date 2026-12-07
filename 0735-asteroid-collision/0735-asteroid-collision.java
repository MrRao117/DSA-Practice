class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st = new ArrayDeque<>();
        for(int ast: asteroids){
            if(ast>=0){
                st.push(ast);
            }
            else{
                if(st.isEmpty()){
                    st.push(ast);
                }
                else if(!st.isEmpty() && st.peek()<0){
                    st.push(ast);
                }
                 else{
                    int neg = Math.abs(ast);
                    boolean destroyed = false;
                    while(!st.isEmpty() && ast<0 && st.peek()>0){
                        if(st.peek()< neg){
                            st.pop();
                        }
                        else if(st.peek()>neg){
                            destroyed = true;
                            break;
                        }
                        else{
                            st.pop();
                            destroyed = true;
                            break;
                        }
                    }
                    if(destroyed==false){
                        st.push(ast);
                    }
                }
            }
        }

        int ans[] = new int[st.size()];
        int k = ans.length-1;
        while(!st.isEmpty()){
            ans[k] = st.pop();
            k--;
        }
        return ans;
    }
}